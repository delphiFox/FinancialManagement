package org.demch.report;

import org.demch.store.UserData;
import org.demch.store.Wallet;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BalanceReportTest {
    @Test
    void build() {
        var userData = new UserData();
        userData.getWallet().getOperations().add(new Wallet.Operation(Wallet.OPERATION_TYPE.INCOME, "Категория", 100, LocalDate.now()));
        userData.getWallet().getOperations().add(new Wallet.Operation(Wallet.OPERATION_TYPE.EXPENSE, "Категория", 100, LocalDate.now()));

        var t = new BalanceReport(LocalDate.now().minusDays(1));
        assertDoesNotThrow(() -> t.build(userData));

        var t2 = new BalanceReport(null);
        assertDoesNotThrow(() -> t2.build(userData));
    }
}