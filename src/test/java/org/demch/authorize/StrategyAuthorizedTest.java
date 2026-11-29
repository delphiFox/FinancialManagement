package org.demch.authorize;

import org.demch.store.Users;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StrategyAuthorizedTest {
    @Test
    void check() {
        Authorized r = StrategyAuthorized.check("loginNewUser pass");
        assertInstanceOf(NewUserAuthorized.class, r);

        Users.register("login", "pass");
        r = StrategyAuthorized.check("login pass");
        assertInstanceOf(ExistUserAuthorized.class, r);
    }

    @Test
    void run() {
        var t = new NewUserAuthorized(new String[] { "login", "pass" });
        assertDoesNotThrow(t::run);
    }
}