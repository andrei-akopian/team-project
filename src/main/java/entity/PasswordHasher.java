package entity;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** Hashes and verifies salted passwords with the JDK PBKDF2 implementation. */
public class PasswordHasher {
    private static final int ITERATIONS = 600000;

    /**
     * Generates a random salt and hashes the supplied password.
     * @param password raw password; it is not trimmed
     * @return a Base64 salt and hash separated by a colon
     * @throws IllegalStateException if the password hashing algorithm is unavailable
     */
    public static String hash(String password) {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        byte[] hash = calculateHash(password, salt);
        return Base64.getEncoder().encodeToString(salt) + ":"
        + Base64.getEncoder().encodeToString(hash);
    }

    /**
     * Checks a password; null or malformed credentials return false.
     * @param password raw password; it is not trimmed
     * @param storedHash stored salt and hash, or null if unavailable
     * @return true only if the password matches a well-formed stored hash
     * @throws IllegalStateException if the password hashing algorithm is unavailable
     */
    public static boolean verify(String password, String storedHash) {
        if (password == null || storedHash == null) {
            return false;
        }
        String[] parts = storedHash.split(":", -1);
        if (parts.length != 2) {
            return false;
        }
        try {
            byte[] salt = Base64.getDecoder().decode(parts[0]);
            byte[] expectedHash = Base64.getDecoder().decode(parts[1]);
            if (salt.length != 16 || expectedHash.length != 32) {
                return false;
            }
            return MessageDigest.isEqual(expectedHash, calculateHash(password, salt));
        }
        catch (IllegalArgumentException e) {
            return false;
        }
    }

    private static byte[] calculateHash(String password, byte[] salt) {
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, 256);
        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            return factory.generateSecret(spec).getEncoded();
        }
        catch (GeneralSecurityException e) {
            throw new IllegalStateException("Password hashing is unavailable.", e);
        }
        finally {
            spec.clearPassword();
        }
    }
}
