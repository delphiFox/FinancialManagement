package org.demch.process;

import org.demch.exception.OperationException;
import org.demch.store.UserData;

import java.util.Scanner;

/**
 * Выполняет перевод между счетами двух пользователей
 */
public class TransferBetweenAccountProcess extends BaseProcess implements Process {
    private TransferBetweenAccountProcess(UserData userData, Scanner sc) {
        super(userData, sc);
    }

    public static Process from(UserData userData, Scanner sc) {
        return new TransferBetweenAccountProcess(userData, sc);
    }

    @Override
    public void run() {
        System.out.println("Для перевода между кошельками введите логин получателя и через пробел сумму");
        System.out.println("Для возврата в меню выбора введите q");
        userData.printBalance();

        while (sc.hasNext()) {
            String value = sc.nextLine();
            if ("q".equals(value))
                return;

            try {
                Object[] userAndSumArray = Process.validateAndReturnNameAndSum(value);
                String recipient = (String) userAndSumArray[0];
                double sum = (double) userAndSumArray[1];
                this.userData.transfer(recipient, sum);
            } catch (OperationException e) {
                System.err.println(e.getMessage());
                System.out.println("Введите логин получателя и через пробел сумму (для возврата в меню введите q)");
            }
        }
    }
}
