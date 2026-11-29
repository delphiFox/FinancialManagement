package org.demch.report;

import org.demch.store.Category;
import org.demch.store.UserData;
import org.demch.store.Wallet;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static java.util.Objects.isNull;

public class SummaryCategoryReport extends BaseReport implements Report {
    public SummaryCategoryReport(LocalDate date) {
        super(date);
    }
    @Override
    public void build(UserData userData) {
        System.out.println("Бюджет и оставщийся лимит для каждой категории");

        Map<String, List<Wallet.Operation>> expenses = userData.getWallet().getOperations().stream()
                .filter(o -> o.type() == Wallet.OPERATION_TYPE.EXPENSE)
                .filter(o -> this.date == null || o.date().isAfter(this.date.minusDays(1L)))
                .collect(Collectors.groupingBy(Wallet.Operation::category));

        if (expenses.isEmpty()) {
            System.out.println("Пользователь не имеет категорий");
            return;
        }

        expenses.forEach((k, v) -> {
            Category category = userData.getCategory(k);
            if (isNull(category))
                throw new RuntimeException("Категория %s не найдена".formatted(k));

            System.out.printf("Для категории %s установленный бюджет %.2f р., оставшийся баланс: %.2f р.\n", k, category.getLimit(), category.getCurrentBalance());
        });
    }
}
