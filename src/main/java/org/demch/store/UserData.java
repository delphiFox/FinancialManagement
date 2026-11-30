package org.demch.store;

import lombok.Getter;
import lombok.Setter;
import org.demch.exception.OperationException;

import java.util.HashSet;
import java.util.Set;

/**
 * Изменяет данные пользователя (добавляет категории, операции доходов и расходов, выполняет переводы)
 */
@Getter
@Setter
public class UserData {
    private AuthorizedData authorizedData;
    private Set<Category> categories;
    private Wallet wallet;

    public UserData() {
        categories = new HashSet<>();
        wallet = new Wallet();
    }

    public void addCategory(String name, double limit) {
        for (var category : categories) {
            if (category.getName().equalsIgnoreCase(name)) {
                category.setLimit(limit);
                Users.updateFileStore();
                System.out.printf("Для категории %s установлен лимит %.2f р.\n", name, limit);
                return;
            }
        }

        categories.add(new Category(name, limit));
        Users.updateFileStore();
        System.out.printf("Категория %s добавлена%n", name);
    }

    public void changeMoney(String name, double sum) {
        for (var category : categories) {
            if (category.getName().equalsIgnoreCase(name)) {
                if (category.expense(sum)) {
                    wallet.addExpense(name, sum);
                    Users.updateFileStore();
                    System.out.printf("Добавлена операция расхода по категории %s на сумму %.2f р.\n", category.getName(), sum);
                }
                return;
            }
        }

        wallet.addIncome(name, sum);
        Users.updateFileStore();
        System.out.printf("Добавлен доход от источника %s на сумму %.2f р.\n", name, sum);
    }

    public void transfer(String recipient, double sum) throws OperationException {
        if (recipient.equals(authorizedData.login()))
            throw new OperationException("Самому себе переводы не делаем");

        UserData recipientUserData = Users.getUser(recipient);

        if (this.wallet.getFundBalance() - sum < 0)
            throw new OperationException("Баланс не позволяет списать такую сумму, перевод невозможен");

        wallet.credit(sum);
        recipientUserData.wallet.debit(sum);
        System.out.printf("Выполнен перевод %s -> %s на сумму %.2f р.\n", authorizedData.login(), recipientUserData.getAuthorizedData().login(), sum);
        printBalance();

        Users.updateFileStore();
    }

    public Category getCategory(String name) {
        for (var category : categories)
            if (category.getName().equals(name))
                return category;

        return null;
    }

    public void printCategories() {
        if (categories.isEmpty())
            System.out.println("Пользователь не имеет категорий");
        else {
            System.out.println("Категории пользователя:");
            categories.forEach(c -> System.out.printf("- %-15s   %.2f р.\n", c.getName(), c.getLimit()));
        }
    }

    public void printBalance() {
        System.out.printf("Текущий баланс: %.2f р.\n", wallet.getFundBalance());
    }
}
