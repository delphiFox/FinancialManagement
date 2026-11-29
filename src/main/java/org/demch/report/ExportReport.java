package org.demch.report;

import org.demch.store.UserData;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

/**
 * Выгрузка иформации по пользователю в файл в формате JSON
 */
public class ExportReport extends BaseReport implements Report {
    public ExportReport(LocalDate date) {
        super(date);
    }

    @Override
    public void build(UserData userData) {
        System.out.println("Экспорт данных. В модальном окне сохранения введите наименование файла и нажмите Сохранить");

        var root = new JSONObject();
        root.put("login", userData.getAuthorizedData().login());

        var categories = new JSONArray();
        for (var c : userData.getCategories()) {
            var category = new JSONObject();
            category.put("name", c.getName());
            category.put("limit", c.getLimit());
            category.put("currentBalance", c.getCurrentBalance());
            categories.put(category);
        }
        root.put("categories", categories);

        var wallet = new JSONObject();
        wallet.put("fundBalance", userData.getWallet().getFundBalance());

        var operations = new JSONArray();
        for (var o : userData.getWallet().getOperations()) {
            var operation = new JSONObject();
            operation.put("type", o.type());
            operation.put("category", o.category());
            operation.put("sum", o.sum());
            operation.put("date", o.date());
            operations.put(operation);
        }
        wallet.put("operations", operations);

        root.put("wallet", wallet);

        save(root.toString());
    }

    private void save(String message) {
        var fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Введите название или выберите файл для сохранения");
        var filter = new FileNameExtensionFilter("JSON", "json");
        fileChooser.setFileFilter(filter);
        int userSelection = fileChooser.showSaveDialog(null);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (var writer = new FileWriter(file)) {
                writer.write(message);
                writer.flush();
            } catch (IOException e) {
                System.err.println("Ошибка записи в файл: " + e.getMessage());
            }
        }
    }
}
