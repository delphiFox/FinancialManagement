package org.demch.report;

import org.demch.store.UserData;
import org.demch.store.Wallet;

import java.time.LocalDate;

import static java.util.Objects.nonNull;

/**
 * Отчет по общей сумме доходов и расходов
 */
public class BalanceReport extends BaseReport implements Report {
    public BalanceReport(LocalDate date) {
        super(date);
    }

    @Override
    public void build(UserData userData) {
        System.out.println("Общая сумма доходов и расходов");
        if (nonNull(date))
            System.out.println("Дата начала: " + date);

        double sumIncome = userData.getWallet().getOperations().stream()
                .filter(o -> o.type() == Wallet.OPERATION_TYPE.INCOME)
                .filter(o -> this.date == null || o.date().isAfter(this.date.minusDays(1L)))
                .map(Wallet.Operation::sum)
                .reduce(0.0, Double::sum);

        double sumExpense = userData.getWallet().getOperations().stream()
                .filter(o -> o.type() == Wallet.OPERATION_TYPE.EXPENSE)
                .filter(o -> this.date == null || o.date().isAfter(this.date.minusDays(1L)))
                .map(Wallet.Operation::sum)
                .reduce(0.0, Double::sum);

        if (nonNull(date)) {
            System.out.printf("Сумма доходов за период с %s по текущий день:  %.2f р.\n", date, sumIncome);
            System.out.printf("Сумма расходов за период с %s по текущий день: %.2f р.\n", date, sumExpense);
        } else {
            System.out.printf("Сумма доходов за весь период:  %.2f р.\n", sumIncome);
            System.out.printf("Сумма расходов за весь период: %.2f р.\n", sumExpense);
        }
    }
}
