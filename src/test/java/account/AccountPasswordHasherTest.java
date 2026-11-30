package account;

import entity.PasswordHasher;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests password hashing, salt generation, and invalid stored credentials. */
public class AccountPasswordHasherTest {
    /** A stored hash verifies the original password without removing spaces. */
    @Test
    void testHashVerifiesExactPassword() {
        String hash = PasswordHasher.hash(" secret ");
        assertNotEquals(" secret ", hash);
        assertTrue(PasswordHasher.verify(" secret ", hash));
        assertFalse(PasswordHasher.verify("secret", hash));
    }

    /** Equal passwords receive different salts and still verify correctly. */
    @Test
    void testHashUsesDifferentSalts() {
        String first = PasswordHasher.hash("secret");
        String second = PasswordHasher.hash("secret");
        assertNotEquals(first, second);
        assertTrue(PasswordHasher.verify("secret", first));
        assertTrue(PasswordHasher.verify("secret", second));
    }

    /** An incorrect password must not verify. */
    @Test
    void testVerifyRejectsWrongPassword() {
        assertFalse(PasswordHasher.verify("wrong", PasswordHasher.hash("secret")));
    }

    /** Missing or malformed hashes produce false rather than an exception. */
    @Test
    void testVerifyRejectsMalformedCredentials() {
        assertFalse(PasswordHasher.verify(null, "hash"));
        assertFalse(PasswordHasher.verify("secret", null));
        assertFalse(PasswordHasher.verify("secret", ""));
        assertFalse(PasswordHasher.verify("secret", "%%%:%%%"));
        assertFalse(PasswordHasher.verify("secret", "AA==:AA=="));
    }
}
