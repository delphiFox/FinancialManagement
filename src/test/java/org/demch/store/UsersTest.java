package org.demch.store;

import org.demch.exception.AuthorizedException;
import org.demch.exception.OperationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsersTest {
    @Test
    void getUser() throws OperationException {
        Users.register("login", "pass");

        UserData userData = Users.getUser("login");
        assertEquals("login", userData.getAuthorizedData().login());
    }

    @Test
    void getUser_notFound() {
        assertThrows(OperationException.class, () -> Users.getUser("login2"));
    }

    @Test
    void authorize_fail() {
        Users.register("login", "pass");
        assertThrows(AuthorizedException.class, () -> Users.authorize("login", "pass2"));
    }

    @Test
    void authorize() {
        Users.register("login", "pass");
        UserData userData = Users.authorize("login", "pass");
        assertEquals("login", userData.getAuthorizedData().login());
    }
}