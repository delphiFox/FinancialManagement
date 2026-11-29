package org.demch.process;

import org.demch.exception.OperationException;
import org.demch.report.Report;
import org.demch.store.UserData;

import java.util.Scanner;

/**
 * Класс-стратегия запускает формирование нужного отчета
 */
public class ReportDataProcess extends BaseProcess implements Process {
    private ReportDataProcess(UserData userData, Scanner sc) {
        super(userData, sc);
    }

    public static Process from(UserData userData, Scanner sc) {
        return new ReportDataProcess(userData, sc);
    }

    @Override
    public void run() {
        System.out.println("Для отображения общей суммы доходов и расходов введите 1 и [опционально дату] начала подсчета (пример: 1 20.01.2026)");
        System.out.println("Для отображения общей суммы расходов в разрезе каждой категории введите 2 и [опционально дату] начала подсчета (пример: 2 20.01.2026)");
        System.out.println("Для отображения расходов по определенной категории введите наименование категории и [опционально дату] начала подсчета (пример: Развлечения 20.01.2026)");
        System.out.println("Для отображения бюджета и оставшегося лимита для каждой категории введите 3");
        System.out.println("Для экспорта данных введите 4");
        System.out.println("Для возврата в меню выбора введите q");

        while (sc.hasNext()) {
            String value = sc.nextLine();
            if ("q".equals(value))
                return;

            try {
                Report report = Process.validateAndReturnReportType(value);
                report.build(this.userData);
            } catch (OperationException e) {
                System.err.println(e.getMessage());
                System.out.println("Введите заново формат отчета и опционально дату начала подсчета (примеры: 1 01.01.2026, категория 20.01.2026)");
            }
        }
    }
}
