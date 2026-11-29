package org.demch.store;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WalletTest {
    @Test
    void addIncome() {
        var w = new Wallet();
        w.addIncome("Зарплата", 15000);
        assertEquals(15000D, w.getFundBalance());
    }

    @Test
    void addExpense_zero() {
        var w = new Wallet();
        w.setFundBalance(300);
        w.addExpense("Рзавлечения", 300);
        assertEquals(0.0, w.getFundBalance());
    }

    @Test
    void addExpense_negative() {
        var w = new Wallet();
        w.setFundBalance(300);
        w.addExpense("Рзавлечения", 301);
        assertEquals(-1.0, w.getFundBalance());
    }

    @Test
    void debit() {
        var w = new Wallet();
        w.setFundBalance(300);
        w.debit(-300);
        assertEquals(600.0, w.getFundBalance());
    }

    @Test
    void credit() {
        var w = new Wallet();
        w.setFundBalance(300);
        w.credit(-300);
        assertEquals(0.0, w.getFundBalance());
    }
}