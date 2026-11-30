package use_case.signup;

import entity.User;

/** Account lookups and storage needed by the signup use case. */
public interface SignupUserDataAccessInterface {
    /**
     * Checks whether an account with this username exists.
     * @param username account username
     * @return true if an account with this username exists
     */
    boolean existsByName(String username);
    /**
     * Saves the account and its password hash.
     * @param user account to save
     * @throws IllegalStateException if account storage cannot be read or written
     */
    void save(User user);
}
