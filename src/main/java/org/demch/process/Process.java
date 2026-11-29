package org.demch.process;

import org.demch.exception.OperationException;
import org.demch.report.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public interface Process {
    DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    void run();

    static Object[] validateAndReturnNameAndSum(String message) throws OperationException {
        String[] messageArray = split(message);

        try {
            String category = messageArray[0].strip();
            double limit = Double.parseDouble(messageArray[1].strip());

            if (category.isBlank() || limit < 0)
                throw new UnsupportedOperationException();

            return new Object[] { category, limit };
        } catch (Exception e) {
            throw new OperationException("Ошибка ввода наименования или суммы");
        }
    }

    static Report validateAndReturnReportType(String message) throws OperationException {
        String[] messageArray = split(message);
        LocalDate date = null;

        try {
            if (messageArray.length > 1)
                date = LocalDate.parse(messageArray[1], format);

            return switch (messageArray[0]) {
                case "1" -> new BalanceReport(date);
                case "2" -> new ExpenseCategoryReport(date);
                case "3" -> new SummaryCategoryReport(date);
                case "4" -> new ExportReport(date);
                default -> new ExpenseByCategoryReport(messageArray[0], date);
            };
        } catch (Exception e) {
            throw new OperationException("Ошибка ввода формата отчета или даты");
        }
    }

    private static String[] split(String message) {
        return message.split(" ", 2);
    }
}
