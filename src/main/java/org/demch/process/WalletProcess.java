package org.demch.process;

import org.demch.exception.OperationException;
import org.demch.store.UserData;

import java.util.Scanner;

/**
 * Управляет кошельком пользователя
 */
public class WalletProcess extends BaseProcess implements Process {
    private WalletProcess(UserData userData, Scanner sc) {
        super(userData, sc);
    }

    public static Process from(UserData userData, Scanner sc) {
        return new WalletProcess(userData, sc);
    }

    @Override
    public void run() {
        System.out.println("Чтобы ввести данные о доходе, введите любое наименование источника дохода и через пробел сумму");
        System.out.println("Чтобы ввести данные о расходе, введите наименование имеющейся категории и через пробел сумму");
        System.out.println("Для возврата в меню выбора введите q");

        userData.printCategories();
        userData.printBalance();

        while (sc.hasNext()) {
            String value = sc.nextLine();
            if ("q".equals(value))
                return;

            try {
                Object[] changeMoneyArray = Process.validateAndReturnNameAndSum(value);
                String categoryName = ((String) changeMoneyArray[0]).strip();
                double categorySum = (double) changeMoneyArray[1];
                this.userData.changeMoney(categoryName, categorySum);
            } catch (OperationException e) {
                System.err.println(e.getMessage() + ": " + value);
                System.out.println("Введите данные о доходе или расходе заново (для возврата в меню введите q)");
            }
        }
    }
}
