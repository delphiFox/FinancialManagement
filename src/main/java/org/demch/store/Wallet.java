package org.demch.store;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Кошелек пользователя
 */
public class Wallet {
    public Wallet() {
        operations = new ArrayList<>();
    }

    public enum OPERATION_TYPE {
        INCOME,
        EXPENSE
    }

    public record Operation(OPERATION_TYPE type, String category, double sum, LocalDate date) {
        Operation(OPERATION_TYPE type, String category, double sum) {
            this(type, category, sum, LocalDate.now());
        }
    }

    @Getter
    @Setter
    private double fundBalance;

    @Getter
    private final List<Operation> operations;

    public void addIncome(String source, double sum) {
        var sumModule = abs(sum);
        this.operations.add(new Operation(OPERATION_TYPE.INCOME, source, sumModule));
        this.fundBalance += sumModule;
    }

    public void addExpense(String category, double sum) {
        var sumModule = abs(sum);
        this.operations.add(new Operation(OPERATION_TYPE.EXPENSE, category, sumModule));
        this.fundBalance -= sumModule;

        if (this.fundBalance == 0)
            System.out.println("Внимание! Нулевой баланс - пора зарабатывать");

        if (this.fundBalance < 0)
            System.out.printf("Внимание! Расходы превышают доходы - придется брать кредит. Текущий баланс: %s%n", this.fundBalance);
    }

    void debit(double sum) {
        var sumModule = abs(sum);
        this.fundBalance += sumModule;
    }

    void credit(double sum) {
        var sumModule = abs(sum);
        this.fundBalance -= sumModule;
    }

    private double abs(double sum) {
        return Math.abs(sum);
    }
}
