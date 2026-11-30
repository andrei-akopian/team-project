package use_case.login;

import entity.User;

/** Account lookups and temporary login state needed by the login use case. */
public interface LoginUserDataAccessInterface {
	/**
	 * Checks whether an account with this username exists.
	 * @param username account username
	 * @return true if an account with this username exists
	 */
	boolean existsByName(String username);
	/**
	 * Looks up an account by username.
	 * @param username account username
	 * @return the matching user, or null if no account exists
	 */
	User get(String username);
	/**
	 * Sets the temporary login state without changing the saved accounts.
	 * @param name current username, or null to clear it
	 */
	void setCurrentUsername(String name);
}
