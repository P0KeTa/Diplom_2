import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static data.TestData.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.*;
import static steps.UserSteps.*;

public class CreateUserAPITest extends BaseTestAPI {

    @DisplayName("Создание уникального пользователя")
    @Test
    public void createCourierValidDataTest() {
        response.then()
                .statusCode(HTTP_OK)
                .assertThat().body("success", equalTo(true))
                .assertThat().body("user.email", equalTo(EMAIL))
                .assertThat().body("user.name", equalTo(NAME))
                .assertThat().body("accessToken", allOf(not(emptyString()), not(nullValue())))
                .assertThat().body("refreshToken", allOf(not(emptyString()), not(nullValue())));
    }

    @DisplayName("Создание пользователя, который уже зарегистрирован")
    @Test
    public void createCourierSameDataTest() {
        createUser(userForCreate)
                .then()
                .statusCode(HTTP_FORBIDDEN)
                .assertThat().body("success", equalTo(false))
                .assertThat().body("message", equalTo("User already exists"));
    }

    @DisplayName("Создание пользователя без поля email")
    @Test
    public void createCourierWithoutEmailFieldTest() {
        userForCreate.setEmail("");
        createUser(userForCreate)
                .then()
                .statusCode(HTTP_FORBIDDEN)
                .assertThat().body("success", equalTo(false))
                .assertThat().body("message", equalTo("Email, password and name are required fields"));
    }

    @DisplayName("Создание пользователя без поля password")
    @Test
    public void createCourierWithoutPasswordFieldTest() {
        userForCreate.setPassword("");
        createUser(userForCreate)
                .then()
                .statusCode(HTTP_FORBIDDEN)
                .assertThat().body("success", equalTo(false))
                .assertThat().body("message", equalTo("Email, password and name are required fields"));
    }

    @DisplayName("Создание пользователя без поля name")
    @Test
    public void createCourierWithoutNameFieldTest() {
        userForCreate.setName("");
        createUser(userForCreate)
                .then()
                .statusCode(HTTP_FORBIDDEN)
                .assertThat().body("success", equalTo(false))
                .assertThat().body("message", equalTo("Email, password and name are required fields"));
    }

}
