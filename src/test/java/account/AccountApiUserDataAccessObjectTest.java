package account;

import data_access.ApiUserDataAccessObject;
import entity.User;
import entity.UserFactory;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Exercises the API repository across real HTTP connections to a test server. */
public class AccountApiUserDataAccessObjectTest {
    /** Another repository can read a saved account with a URL-encoded username. */
    @Test
    void testSavedAccountCanBeLoadedByAnotherRepository() throws Exception {
        try (AccountApiTestServer api = new AccountApiTestServer()) {
            String username = "用户 + & #";
            ApiUserDataAccessObject users = new ApiUserDataAccessObject(api.baseUri());
            assertFalse(users.existsByName(username));
            assertNull(users.get(username));
            User user = new UserFactory().create(username, "secret");
            users.save(user);
            users.setCurrentUsername(username);

            ApiUserDataAccessObject reloaded = new ApiUserDataAccessObject(api.baseUri());
            assertTrue(reloaded.existsByName(username));
            assertEquals(user.getPasswordHash(), reloaded.get(username).getPasswordHash());
            assertNotEquals("secret", api.getSavedHash(username));
            assertNull(reloaded.getCurrentUsername());
        }
    }

    /** A rejected POST is reported and leaves the original account on the server. */
    @Test
    void testServerRejectionDoesNotLookLikeSuccess() throws Exception {
        try (AccountApiTestServer api = new AccountApiTestServer()) {
            ApiUserDataAccessObject users = new ApiUserDataAccessObject(api.baseUri());
            User user = new UserFactory().create("Jean", "original");
            User duplicate = new UserFactory().create("Jean", "different");
            users.save(user);
            assertThrows(IllegalStateException.class, () -> {
                users.save(duplicate);
            });
            assertEquals(user.getPasswordHash(), users.get("Jean").getPasswordHash());
        }
    }
}
