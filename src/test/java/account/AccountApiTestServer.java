package account;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** A local test server that implements the course account API contract. */
class AccountApiTestServer implements AutoCloseable {
    private final HttpServer server;
    private final ObjectMapper mapper = new ObjectMapper();
    private final Map<String, String> accounts = new ConcurrentHashMap<>();

    AccountApiTestServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/checkIfUserExists", this::handleAccount);
        server.createContext("/user", this::handleAccount);
        server.start();
    }

    URI baseUri() {
        return URI.create("http://127.0.0.1:" + server.getAddress().getPort());
    }

    String getSavedHash(String username) {
        return accounts.get(username);
    }

    private void handleAccount(HttpExchange exchange) throws IOException {
        try {
            ObjectNode response = mapper.createObjectNode();
            int status = 400;
            String path = exchange.getRequestURI().getPath();
            if ("POST".equals(exchange.getRequestMethod()) && "/user".equals(path)) {
                JsonNode request = mapper.readTree(exchange.getRequestBody());
                if ("application/json".equals(exchange.getRequestHeaders().getFirst("Content-Type"))
                    && request.path("username").isTextual() && request.path("password").isTextual()) {
                    String previous = accounts.putIfAbsent(request.get("username").textValue(),
                        request.get("password").textValue());
                    status = previous == null ? 200 : 409;
                }
            }
            else if ("GET".equals(exchange.getRequestMethod())) {
                String query = exchange.getRequestURI().getRawQuery();
                if (query != null && query.startsWith("username=") && !query.contains("&")) {
                    String username = URLDecoder.decode(query.substring("username=".length()), "UTF-8");
                    String hash = accounts.get(username);
                    status = hash == null ? 404 : 200;
                    if (hash != null && "/user".equals(path)) {
                        ObjectNode user = response.putObject("user");
                        user.put("username", username);
                        user.put("password", hash);
                    }
                }
            }
            response.put("status_code", status);
            byte[] body = mapper.writeValueAsBytes(response);
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(status, body.length);
            try (OutputStream output = exchange.getResponseBody()) {
                output.write(body);
            }
        }
        finally {
            exchange.close();
        }
    }

    /** Stops the test server and frees its port. */
    @Override
    public void close() {
        server.stop(0);
    }
}
