package data;

import net.datafaker.Faker;

public class TestData {
    //Данные пользователя
    static Faker faker = new Faker();
    public static final String EMAIL = faker.internet().emailAddress();
    public static final String PASSWORD = faker.internet().password();
    public static final String NAME = faker.name().firstName();

    //Данные запросов
    public static final String PATH_USER_REGISTER = "/api/auth/register";
    public static final String PATH_USER_DELETE = "/api/auth/user";
    public static final String PATH_USER_LOGIN = "/api/auth/login";
    public static final String PATH_ORDER_CREATE = "/api/orders";
    public static final String PATH_ORDER_GET_INGREDIENTS = "/api/ingredients";
}
