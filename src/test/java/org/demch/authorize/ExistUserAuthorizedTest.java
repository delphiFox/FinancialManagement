package org.demch.authorize;

import org.demch.store.Users;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExistUserAuthorizedTest {
    @Test
    void run() {
        Users.register("login", "pass");

        var t = new ExistUserAuthorized(new String[] { "login", "pass" });
        assertDoesNotThrow(t::run);
    }
}