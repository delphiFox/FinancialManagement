package org.demch.authorize;

import org.demch.store.Users;

import static org.demch.authorize.Authorized.authorizedDataValid;

public class StrategyAuthorized {
    public static Authorized check(String message) {
        String[] authorizedData = authorizedDataValid(message);

        if (Users.userExist(authorizedData[0]))
            return new ExistUserAuthorized(authorizedData);
        else {
            return new NewUserAuthorized(authorizedData);
        }
    }
}
