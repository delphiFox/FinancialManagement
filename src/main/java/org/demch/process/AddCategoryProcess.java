package org.demch.process;

import org.demch.exception.OperationException;
import org.demch.store.UserData;

import java.util.Scanner;

/**
 * Создает новую категорию и её бюджет
 */
public class AddCategoryProcess extends BaseProcess implements Process {
    private AddCategoryProcess(UserData userData, Scanner sc) {
        super(userData, sc);
    }

    public static Process from(UserData userData, Scanner sc) {
        return new AddCategoryProcess(userData, sc);
    }

    @Override
    public void run() {
        System.out.println("Для создания категории расходов вводите её наименование и через пробел бюджет");
        System.out.println("При совпадении категории лимит будет обновлен");
        System.out.println("Для возврата в меню выбора введите q");

        userData.printCategories();

        while (sc.hasNext()) {
            String value = sc.nextLine();
            if ("q".equals(value))
                return;

            try {
                Object[] categoryArray = Process.validateAndReturnNameAndSum(value);
                String categoryName = (String) categoryArray[0];
                double categoryLimit = (double) categoryArray[1];
                this.userData.addCategory(categoryName, categoryLimit);
            } catch (OperationException e) {
                System.err.println(e.getMessage() + ": " + value);
                System.out.println("Введите категорию и бюджет заново (для возврата в меню введите q)");
            }
        }
    }
}
