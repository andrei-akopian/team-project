package data_access;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import entity.User;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import use_case.login.LoginUserDataAccessInterface;
import use_case.signup.SignupUserDataAccessInterface;

/** Reads and saves accounts through the CSC207 API and keeps login state in memory. */
public class ApiUserDataAccessObject
    implements LoginUserDataAccessInterface, SignupUserDataAccessInterface {
    private static final int TIMEOUT_MILLIS = 3000;
    private final URI apiBase;
    private final ObjectMapper mapper = new ObjectMapper();
    private String currentUsername;

    /**
     * Creates an account repository for the given API server.
     * @param apiBase base address of the account API
     */
    public ApiUserDataAccessObject(URI apiBase) {
        this.apiBase = apiBase;
    }

    /** {@inheritDoc} */
    @Override
    public boolean existsByName(String username) {
        JsonNode response = request("/checkIfUserExists", username, null);
        return checkLookupStatus(response);
    }

    /** {@inheritDoc} */
    @Override
    public User get(String username) {
        JsonNode response = request("/user", username, null);
        if (!checkLookupStatus(response)) {
            return null;
        }
        JsonNode user = response.path("user");
        if (!username.equals(user.path("username").asText()) || !user.path("password").isTextual()) {
            throw new IllegalStateException("Invalid account API response.");
        }
        return new User(username, user.path("password").textValue());
    }

    /** {@inheritDoc} */
    @Override
    public void save(User user) {
        ObjectNode account = mapper.createObjectNode();
        account.put("username", user.getUsername());
        account.put("password", user.getPasswordHash());
        JsonNode response = request("/user", null, account);
        if (response.path("status_code").intValue() != HttpURLConnection.HTTP_OK) {
            throw new IllegalStateException("The account API could not save the account.");
        }
    }

    /** {@inheritDoc} */
    @Override
    public void setCurrentUsername(String name) {
        currentUsername = name;
    }

    /**
     * Returns the username for this application session.
     * @return current username, or null when nobody is logged in
     */
    public String getCurrentUsername() {
        return currentUsername;
    }

    private boolean checkLookupStatus(JsonNode response) {
        int status = response.path("status_code").intValue();
        if (status == HttpURLConnection.HTTP_NOT_FOUND) {
            return false;
        }
        if (status != HttpURLConnection.HTTP_OK) {
            throw new IllegalStateException("The account API could not look up the account.");
        }
        return true;
    }

    private JsonNode request(String path, String username, ObjectNode account) {
        HttpURLConnection connection = null;
        try {
            if (username != null) {
                path += "?username=" + URLEncoder.encode(username, "UTF-8");
            }
            connection = (HttpURLConnection) apiBase.resolve(path).toURL().openConnection();
            connection.setConnectTimeout(TIMEOUT_MILLIS);
            connection.setReadTimeout(TIMEOUT_MILLIS);
            connection.setInstanceFollowRedirects(false);
            connection.setRequestProperty("Accept", "application/json");
            if (account != null) {
                connection.setRequestMethod("POST");
                connection.setRequestProperty("Content-Type", "application/json");
                connection.setDoOutput(true);
                try (OutputStream output = connection.getOutputStream()) {
                    mapper.writeValue(output, account);
                }
            }
            int httpStatus = connection.getResponseCode();
            boolean successful = httpStatus >= 200 && httpStatus < 300;
            try (InputStream input = successful ? connection.getInputStream() : connection.getErrorStream()) {
                if (input != null) {
                    JsonNode response = mapper.readTree(input);
                    if (response != null && response.path("status_code").isInt()
                        && (successful || httpStatus == response.path("status_code").intValue())) {
                        return response;
                    }
                }
            }
            throw new IllegalStateException("Invalid account API response.");
        }
        catch (IOException e) {
            throw new IllegalStateException("Unable to reach the account API or read its response.");
        }
        finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}
