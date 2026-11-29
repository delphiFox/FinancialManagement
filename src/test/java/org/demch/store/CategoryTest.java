package org.demch.store;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CategoryTest {
    @Test
    void expense_remainingNegate() {
        var c = new Category("Категория", 100);
        assertFalse(c.expense(101));
    }

    @Test
    void expense_less80() {
        var c = new Category("Категория", 100, 100);
        assertTrue(c.expense(81));
    }

    @Test
    void expense() {
        var c = new Category("Категория", 100, 100);
        assertTrue(c.expense(80));
    }

    @Test
    void expense_zero() {
        var c = new Category("Категория", 100, 100);
        assertTrue(c.expense(100));
    }
}