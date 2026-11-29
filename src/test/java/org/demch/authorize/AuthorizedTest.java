package org.demch.authorize;

import org.demch.exception.AuthorizedException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthorizedTest {
    @Test
    void authorizedDataValid_ok() {
        String[] r = Authorized.authorizedDataValid("login pass");
        assertEquals("login", r[0]);
        assertEquals("pass", r[1]);
    }

    @Test
    void authorizedDataValid_loginBlank() {
        assertThrows(AuthorizedException.class, () -> Authorized.authorizedDataValid("  login  "));
    }

    @Test
    void authorizedDataValid_passBlank() {
        assertThrows(AuthorizedException.class, () -> Authorized.authorizedDataValid("login  "));
    }
}