package org.demch.report;

import org.demch.store.UserData;
import org.demch.store.Wallet;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.Objects.nonNull;

/**
 * Отчет по общей сумме расходов в разрезе каждой категории
 */
public class ExpenseCategoryReport extends BaseReport implements Report {
    public ExpenseCategoryReport(LocalDate date) {
        super(date);
    }

    @Override
    public void build(UserData userData) {
        System.out.println("Общая сумма расходов в разрезе каждой категории");
        if (nonNull(date))
            System.out.println("Дата начала: " + date);

        Map<String, List<Wallet.Operation>> expenses = userData.getWallet().getOperations().stream()
                .filter(o -> o.type() == Wallet.OPERATION_TYPE.EXPENSE)
                .filter(o -> this.date == null || o.date().isAfter(this.date.minusDays(1L)))
                .collect(Collectors.groupingBy(Wallet.Operation::category));

        if (expenses.isEmpty()) {
            System.out.println("Пользователь не имеет категорий");
            return;
        }

        expenses.forEach((k, v) -> {
            double sum = v.stream()
                    .map(Wallet.Operation::sum)
                    .reduce(0.0, Double::sum);
            System.out.printf("Категория %-15s %.2f р.\n", k, sum);
        });
    }
}
