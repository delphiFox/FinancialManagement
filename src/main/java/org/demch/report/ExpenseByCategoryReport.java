package org.demch.report;

import org.demch.store.Category;
import org.demch.store.UserData;
import org.demch.store.Wallet;

import java.time.LocalDate;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

/**
 * Отчет по расходам конкретной категории
 */
public class ExpenseByCategoryReport extends BaseReport implements Report {
    private final String category;

    public ExpenseByCategoryReport(String category, LocalDate date) {
        super(date);
        this.category = category;
    }
    @Override
    public void build(UserData userData) {
        System.out.printf("Расходы по категории %s%n", this.category);
        if (nonNull(date))
            System.out.println("Дата начала: " + date);

        Category category = userData.getCategory(this.category);
        if (isNull(category)) {
            System.out.printf("Пользователь не имеет указанной категории (%s)%n", this.category);
            return;
        }

        double sumExpense = userData.getWallet().getOperations().stream()
                .filter(o -> o.type() == Wallet.OPERATION_TYPE.EXPENSE)
                .filter(o -> this.date == null || o.date().isAfter(this.date.minusDays(1L)))
                .filter(o -> o.category().equals(this.category))
                .map(Wallet.Operation::sum)
                .reduce(0.0, Double::sum);

        if (nonNull(date))
            System.out.printf("Сумма расходов за период с %s по категории %s: %.2f р.\n", date, this.category, sumExpense);
        else
            System.out.printf("Сумма расходов за весь период по категории %s: %.2f р.\n", this.category, sumExpense);
    }
}
