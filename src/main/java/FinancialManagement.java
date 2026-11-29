import org.demch.authorize.StrategyAuthorized;
import org.demch.exception.AuthorizedException;
import org.demch.process.*;
import org.demch.store.UserData;

import java.util.Scanner;

import static java.util.Objects.requireNonNull;
import static org.demch.store.Users.initLocalStore;

public class FinancialManagement {
    private final static String CATEGORY_PROCESS = "1";
    private final static String WALLET_PROCESS = "2";
    private final static String TRANSFER_BETWEEN_ACCOUNT_PROCESS = "3";
    private final static String REPORT_DATA_PROCESS = "4";
    private final static String REFERENCE_DATA_PROCESS = "help";

    private static boolean authorized = false;

    public static void main(String[] args)  {
        System.out.println("[ Приложение по учету финансов ]");
        System.out.println("[ Введите через пробел логин и пароль для авторизации или регистрации ]");
        System.out.println("[ Для завершения работы введите 'q' ]\n");

        initLocalStore();

        UserData user = null;

        try (var sc = new Scanner(System.in)) {
            while (sc.hasNext()) {
                String message = sc.nextLine();

                if (message.isEmpty())
                    continue;
                if ("q".equals(message))
                    return;

                try {
                    if (!authorized) {
                        user = StrategyAuthorized.check(message).run();
                        authorized = true;
                    }
                    requireNonNull(user);
                } catch (AuthorizedException e) {
                    System.err.println(e.getMessage());
                    return;
                }

                switch (message) {
                    case CATEGORY_PROCESS -> AddCategoryProcess.from(user, sc).run();
                    case WALLET_PROCESS -> WalletProcess.from(user, sc).run();
                    case TRANSFER_BETWEEN_ACCOUNT_PROCESS -> TransferBetweenAccountProcess.from(user, sc).run();
                    case REPORT_DATA_PROCESS -> ReportDataProcess.from(user, sc).run();
                    case REFERENCE_DATA_PROCESS -> ReferenceDataProcess.from(user, sc).run();
                }

                System.out.println("Выберите раздел (q для завершения работы):");
                System.out.println("1 - Добавление категорий, изменение бюджета");
                System.out.println("2 - Ввод доходов и расходов");
                System.out.println("3 - Перевод между кошельками");
                System.out.println("4 - Отчетные данные");
                System.out.println("help - Вывести справку");
            }
        }
    }
}
