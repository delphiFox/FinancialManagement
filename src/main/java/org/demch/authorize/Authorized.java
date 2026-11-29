package org.demch.authorize;

import org.demch.exception.AuthorizedException;
import org.demch.store.UserData;

public interface Authorized {
    UserData run();

    static String[] authorizedDataValid(String message) {
        String[] messageArray = message.split(" ", 2);
        try {
            String login = messageArray[0].strip();
            String pass = messageArray[1].strip();

            if (login.isBlank() || pass.isBlank())
                throw new UnsupportedOperationException();

            return new String[] { login, pass };
        } catch (Exception e) {
            throw new AuthorizedException("Ошибка ввода данных регистрации, работа завершена");
        }
    }
}
