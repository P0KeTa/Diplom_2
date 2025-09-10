import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import java.util.Collections;
import java.util.List;

import static data.TestData.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.*;
import static steps.OrderSteps.*;

public class CreateOrderAPITest extends BaseTestAPI {

    @DisplayName("Создание заказа с авторизацией")
    @Test
    public void createOrderWithAuthorization() {
        String accessToken = response.jsonPath().getString("accessToken");
        response = getListOrder();
        List<String> ingredients = response.jsonPath().getList("data._id");
        List<String> expectedIngredient = Collections.singletonList(ingredients.get(0));

        createOrder(ingredients.get(0), accessToken)
                .then()
                .statusCode(HTTP_OK)
                .assertThat().body("success", equalTo(true))
                .assertThat().body("name", allOf(not(emptyString()), not(nullValue())))
                .assertThat().body("order.ingredients._id", equalTo(expectedIngredient))
                .assertThat().body("order.owner.name", equalTo(NAME))
                .assertThat().body("order.owner.email", equalTo(EMAIL));
    }

    @DisplayName("Создание заказа без авторизации")
    @Test
    public void createOrderWithoutAuthorization() {
        response = getListOrder();
        List<String> ingredients = response.jsonPath().getList("data._id");

        createOrder(ingredients.get(0), "")
                .then()
                .statusCode(HTTP_OK)
                .assertThat().body("success", equalTo(true))
                .assertThat().body("name", allOf(not(emptyString()), not(nullValue())))
                .assertThat().body("order.number", allOf(not(emptyString()), not(nullValue())));
    }

    @DisplayName("Создание заказа с ингредиентами")
    @Test
    public void createOrderWithIngredients() {
        String accessToken = response.jsonPath().getString("accessToken");
        response = getListOrder();
        List<String> ingredients = response.jsonPath().getList("data._id");

        createOrder(ingredients.get(0), accessToken)
                .then()
                .statusCode(HTTP_OK)
                .assertThat().body("success", equalTo(true))
                .assertThat().body("name", allOf(not(emptyString()), not(nullValue())))
                .assertThat().body("order.number", allOf(not(emptyString()), not(nullValue())))
                .assertThat().body("order.owner.name", equalTo(NAME))
                .assertThat().body("order.owner.email", equalTo(EMAIL));
    }

    @DisplayName("Создание заказа без ингредиентов")
    @Test
    public void createOrderWithoutIngredients() {
        String accessToken = response.jsonPath().getString("accessToken");
        createOrder("", accessToken)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .assertThat().body("success", equalTo(false))
                .assertThat().body("message", equalTo("Ingredient ids must be provided"))
                .assertThat().body("order.owner.name", equalTo(NAME))
                .assertThat().body("order.owner.email", equalTo(EMAIL));
    }

    @DisplayName("Создание заказа с неверным хешем ингредиентов")
    @Test
    public void createOrderWithInvalidHashIngredients() {
        String accessToken = response.jsonPath().getString("accessToken");
        createOrder("1234", accessToken)
                .then()
                .statusCode(HTTP_INTERNAL_ERROR);
    }
}
