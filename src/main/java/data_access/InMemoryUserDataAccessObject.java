package data_access;

import entity.User;
import java.util.HashMap;
import java.util.Map;
import use_case.login.LoginUserDataAccessInterface;
import use_case.signup.SignupUserDataAccessInterface;

/** An in-memory account repository for tests and temporary use. */
public class InMemoryUserDataAccessObject
    implements LoginUserDataAccessInterface, SignupUserDataAccessInterface {
    private final Map<String, User> users = new HashMap<>();
    private String currentUsername;

    /** {@inheritDoc} */
    @Override
    public boolean existsByName(String username) {
        return users.containsKey(username);
    }

    /** {@inheritDoc} */
    @Override
    public User get(String username) {
        return users.get(username);
    }

    /** {@inheritDoc} */
    @Override
    public void save(User user) {
        users.put(user.getUsername(), user);
    }

    /** {@inheritDoc} */
    @Override
    public void setCurrentUsername(String name) {
        currentUsername = name;
    }

    /**
     * Returns the temporary login state.
     * @return the current username, or null when nobody is logged in
     */
    public String getCurrentUsername() {
        return currentUsername;
    }
}
