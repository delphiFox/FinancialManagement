package org.demch.crypt;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Вычисляет hash на основе пароля и случайного массива байтов ("соль").
 * В результате в локальном хранилище будет логин, "соль", hash (пароль не храним).
 * При авторизации вычисляется hash на основе введенного пароля и сохраненной "соли".
 * Полученное значение сверяется с сохраненным hash.
 */
public class SHA256Crypt implements Crypt {
    @Override
    public String hash(String pass, byte[] salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt);
            byte[] digest = md.digest(pass.getBytes());
            var sb = new StringBuilder();
            for (byte b : digest)
                sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new UnsupportedOperationException("Не найден алгоритм SHA-256");
        }
    }
}
