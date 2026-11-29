package org.demch.store;

import org.demch.exception.OperationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserDataTest {
    @Test
    void addCategory_updateLimit() {
        var t = new UserData();
        t.getCategories().add(new Category("Категория", 100));
        t.addCategory("КатегориЯ", 200);
        assertEquals(200, t.getCategory("Категория").getLimit());
    }

    @Test
    void addCategory() {
        var t = new UserData();
        t.getCategories().add(new Category("Категория", 100));
        t.addCategory("НоваяКатегория", 100);
        assertEquals(100, t.getCategory("НоваяКатегория").getLimit());
    }

    @Test
    void changeMoney_expense() {
        var t = new UserData();
        t.getCategories().add(new Category("Категория", 100));
        t.changeMoney("Категория", 100);
    }

    @Test
    void changeMoney_income() {
        var t = new UserData();
        t.getCategories().add(new Category("Категория", 100));
        t.changeMoney("Зарплата", 100);
    }

    @Test
    void transfer_self() {
        var t = new UserData();
        var authorizedData = new AuthorizedData("login", null, null);
        t.setAuthorizedData(authorizedData);
        assertThrows(OperationException.class, () -> t.transfer("login", 100));
    }

    @Test
    void transfer_negate() {
        var t = new UserData();
        var authorizedData = new AuthorizedData("login", null, null);
        t.setAuthorizedData(authorizedData);
        t.getWallet().setFundBalance(100);
        assertThrows(OperationException.class, () -> t.transfer("recipient", 101));
    }

    @Test
    void transfer() {
        var t = new UserData();
        var authorizedData = new AuthorizedData("login", null, null);
        t.setAuthorizedData(authorizedData);
        t.getWallet().setFundBalance(100);

        Users.register("recipient", "pass");

        assertDoesNotThrow(() -> t.transfer("recipient", 50));
    }

    @Test
    void getCategory() {
        var t = new UserData();
        assertNull(t.getCategory("Категория"));
    }

    @Test
    void printCategories_empty() {
        var t = new UserData();
        assertDoesNotThrow(t::printCategories);
    }

    @Test
    void printCategories() {
        var t = new UserData();
        t.getCategories().add(new Category("Категория", 100));
        assertDoesNotThrow(t::printCategories);
    }
}