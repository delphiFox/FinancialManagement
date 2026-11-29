package org.demch.authorize;

import org.demch.store.UserData;
import org.demch.store.Users;

/**
 * Авторизует ранее зарегистрированного пользователя
 */
public class ExistUserAuthorized extends BaseUserAuthorized implements Authorized {
    public ExistUserAuthorized(String[] authorizedData) {
        super(authorizedData[0], authorizedData[1]);
    }

    @Override
    public UserData run() {
        UserData user = Users.authorize(this.login, this.pass);
        System.out.printf("Пользователь %s авторизован%n\n", this.login);
        return user;
    }
}
