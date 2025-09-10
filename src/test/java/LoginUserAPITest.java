import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static data.TestData.*;
import static java.net.HttpURLConnection.HTTP_OK;
import static java.net.HttpURLConnection.HTTP_UNAUTHORIZED;
import static org.hamcrest.Matchers.*;
import static steps.UserSteps.*;

public class LoginUserAPITest extends BaseTestAPI {

    @DisplayName("Вход под существующим пользователем")
    @Test
    public void loginUserValidDataTest() {
        loginUser(userForLogin).then()
                .statusCode(HTTP_OK)
                .assertThat().body("success", equalTo(true))
                .assertThat().body("accessToken", allOf(not(emptyString()), not(nullValue())))
                .assertThat().body("refreshToken", allOf(not(emptyString()), not(nullValue())))
                .assertThat().body("user.email", equalTo(EMAIL))
                .assertThat().body("user.name", equalTo(NAME));

    }

    @DisplayName("Вход с неверным логином")
    @Test
    public void loginUserWithInvalidLoginTest() {
        userForLogin.setEmail("David@gmail.com");
        loginUser(userForLogin).then()
                .statusCode(HTTP_UNAUTHORIZED)
                .assertThat().body("success", equalTo(false))
                .assertThat().body("message", equalTo("email or password are incorrect"));
    }

    @DisplayName("Вход с неверным паролем")
    @Test
    public void loginUserWithInvalidPasswordTest() {
        userForLogin.setPassword("4321");
        loginUser(userForLogin).then()
                .statusCode(HTTP_UNAUTHORIZED)
                .assertThat().body("success", equalTo(false))
                .assertThat().body("message", equalTo("email or password are incorrect"));
    }
}
