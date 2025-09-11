import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import models.Order;
import models.User;
import org.junit.After;
import org.junit.Before;

import static data.TestData.*;
import static steps.UserSteps.*;

public class BaseTestAPI {

    Response response;
    User userForCreate;
    User userForLogin;
    Order order;

    public static final String BASE_URL = "https://stellarburgers.nomoreparties.site/";

    @DisplayName("Установка стартовой ссылки ")
    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
        userForCreate = new User(EMAIL, PASSWORD, NAME);
        userForLogin = new User(EMAIL, PASSWORD);
        response = createUser(userForCreate);
    }

    @DisplayName("Удаление пользователя")
    @After
    public void deleteUserModel() {
        try {
            if (response != null) {
                userForLogin.setEmail(EMAIL);
                userForLogin.setPassword(PASSWORD);
                response = loginUser(userForLogin);
                String accessToken = response.jsonPath().getString("accessToken");
                if (accessToken != null) {
                    deleteUser(accessToken);
                } else {
                    System.out.println("accessToken не найден, пользователь не удалён");
                }
            }
        } catch (Exception e) {
            System.out.println("Ошибка при удалении пользователя: " + e.getMessage());
        }
    }
}
