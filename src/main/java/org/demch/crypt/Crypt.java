package org.demch.crypt;

import java.security.SecureRandom;

/**
 * Генерирует "соль" для сохранения в локальном хранилище.
 * В результате у разных пользователей, имеющих одинаковый пароль, будет разный hash.
 */
public interface Crypt {
    String hash(String pass, byte[] salt);

    static byte[] generateSalt() {
        var random = new SecureRandom();
        var salt = new byte[16];
        random.nextBytes(salt);
        return salt;
    }
}
