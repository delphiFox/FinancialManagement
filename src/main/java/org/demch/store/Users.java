package org.demch.store;

import org.demch.crypt.Crypt;
import org.demch.crypt.SHA256Crypt;
import org.demch.exception.AuthorizedException;
import org.demch.exception.OperationException;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

/**
 * Основное хранилище данных
 */
public class Users {
    private static final Map<String, UserData> userStore = new HashMap<>();

    public static boolean userExist(String login) {
        return userStore.containsKey(login);
    }

    public static UserData getUser(String login) throws OperationException {
        if (userExist(login))
            return userStore.get(login);

        throw new OperationException("Пользователь %s не найден".formatted(login));
    }

    public static UserData register(String login, String pass) {
        byte[] salt = Crypt.generateSalt();

        String hash = new SHA256Crypt().hash(pass, salt);

        var user = new UserData();
        user.setAuthorizedData(new AuthorizedData(login, salt, hash));
        userStore.put(login, user);
        updateFileStore();

        return user;
    }

    public static UserData authorize(String login, String pass) {
        UserData user = userStore.get(login);

        String calculatedHash = new SHA256Crypt().hash(pass, user.getAuthorizedData().salt());
        if (!calculatedHash.equals(user.getAuthorizedData().hash()))
            throw new AuthorizedException("Пароль указан не верно, работа завершена");

        return user;
    }

    public static void initLocalStore() {
        var rootArray = new JSONArray(readFileStore());

        for (var e : rootArray) {
            var root = (JSONObject) e;
            var userData = new UserData();

            var user = root.getJSONObject("user");
            String login = user.getString("login");
            String salt = user.getString("salt");
            String hash = user.getString("hash");
            var authorizedData = new AuthorizedData(login, Base64.getDecoder().decode(salt), hash);
            userData.setAuthorizedData(authorizedData);

            var categories = root.getJSONArray("categories");
            for (var c : categories) {
                var category = (JSONObject) c;
                String name = category.getString("name");
                double limit = category.getDouble("limit");
                double currentBalance = category.getDouble("currentBalance");
                userData.getCategories().add(new Category(name, limit, currentBalance));
            }

            var wallet = root.getJSONObject("wallet");
            double fundBalance = wallet.getDouble("fundBalance");
            userData.getWallet().setFundBalance(fundBalance);

            var operations = wallet.getJSONArray("operations");
            for (var o : operations) {
                var operation = (JSONObject) o;
                Wallet.OPERATION_TYPE type = operation.getEnum(Wallet.OPERATION_TYPE.class, "type");
                String category = operation.getString("category");
                double sum = operation.getDouble("sum");
                LocalDate date = LocalDate.parse(operation.getString("date"));
                userData.getWallet().getOperations().add(new Wallet.Operation(type, category, sum, date));
            }

            userStore.put(login, userData);
        }
    }

    public static void updateFileStore() {
        var rootArray = new JSONArray();

        userStore.values().forEach(userData -> {
            var root = new JSONObject();

            var user = new JSONObject();
            user.put("login", userData.getAuthorizedData().login());
            user.put("hash", userData.getAuthorizedData().hash());
            user.put("salt", Base64.getEncoder().encodeToString(userData.getAuthorizedData().salt()));
            root.put("user", user);

            var categories = new JSONArray();
            userData.getCategories().forEach(c -> {
                var category = new JSONObject();
                category.put("name", c.getName());
                category.put("limit", c.getLimit());
                category.put("currentBalance", c.getCurrentBalance());
                categories.put(category);
            });
            root.put("categories", categories);

            var wallet = new JSONObject();
            wallet.put("fundBalance", userData.getWallet().getFundBalance());
            var operations = new JSONArray();
            userData.getWallet().getOperations().forEach(o -> {
                var operation = new JSONObject();
                operation.put("type", o.type());
                operation.put("category", o.category());
                operation.put("sum", o.sum());
                operation.put("date", o.date());
                operations.put(operation);
            });
            wallet.put("operations", operations);
            root.put("wallet", wallet);

            rootArray.put(root);
        });

        writeFileStore(rootArray.toString());
    }

    private static String readFileStore() {
        try {
            return Files.readString(Paths.get("src/main/resources/user_store.json"));
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private static void writeFileStore(String str) {
        try {
            Files.writeString(Paths.get("src/main/resources/user_store.json"), str);
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
