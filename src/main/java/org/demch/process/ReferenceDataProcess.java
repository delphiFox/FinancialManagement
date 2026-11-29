package org.demch.process;

import org.demch.store.UserData;

import java.util.Scanner;

/**
 * Выводит справочные данные с примерами команд
 */
public class ReferenceDataProcess extends BaseProcess implements Process {
    private ReferenceDataProcess(UserData userData, Scanner sc) {
        super(userData, sc);
    }

    public static Process from(UserData userData, Scanner sc) {
        return new ReferenceDataProcess(userData, sc);
    }

    @Override
    public void run() {
        System.out.println("Примеры команд:");
        System.out.println("- войти в систему или зарегистрироваться: Логин Пароль (при отсутствии логина пользователь будет создан, иначе зарегистрирован)");
        System.out.println("- добавить категорию: Развлечения 200 (будет добавлена категория Развлечения с бюджетом 200 р.)");
        System.out.println("- изменить бюджет категории: Развлечения 300 (т.к. категория ранее была добавлена, будет изменен её бюджет на 300 р.)");
        System.out.println("- ввести доход: Зарплата 1000 (будет увеличен баланс на 1000 р., источником которого является зарплата)");
        System.out.println("- ввести расход: Развлечения 50 (т.к. Развлечения является категорией, будет уменьшен её лимит на 50 р.)");
        System.out.println("- перевод между кошельками: Логин 500 (пользователю Логин будет увеличен баланс на сумму 500 р.)");
        System.out.println();

        this.userData.printCategories();
        System.out.println();

        this.userData.printBalance();
    }
}
