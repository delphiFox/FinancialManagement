package org.demch.store;

import lombok.Getter;
import lombok.Setter;

/**
 * Категории пользователя
 */
@Getter
public class Category {
    private final String name;
    @Setter
    private double limit;
    private double currentBalance;

    public Category(String name, double limit) {
        this.name = name;
        this.limit = limit;
        this.currentBalance = limit;
    }

    public Category(String name, double limit, double currentBalance) {
        this.name = name;
        this.limit = limit;
        this.currentBalance = currentBalance;
    }

    public boolean expense(double expenseSum) {
        double moduleExpenseSum = Math.abs(expenseSum);

        double remainingLimit = this.currentBalance - moduleExpenseSum;
        if (remainingLimit < 0) {
            System.out.printf("Расход на сумму %s невозможен (текущий лимит по категории: %s)%n", moduleExpenseSum, this.limit);
            return false;
        }

        this.currentBalance -= moduleExpenseSum;

        if (this.currentBalance * 100 / this.limit < 20)
            System.out.println("Внимание! Остаток лимита по категории менее 80%: " + this.limit);
        if (this.currentBalance == 0)
            System.out.println("Внимание! После расхода лимит по категории исчерпан");

        return true;
    }
}
