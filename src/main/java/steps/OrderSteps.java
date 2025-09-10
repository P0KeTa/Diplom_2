package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static data.TestData.*;
import static io.restassured.RestAssured.given;
import static java.lang.String.format;

public class OrderSteps {

    @Step("Получение списка заказов")
    public static Response getListOrder() {
        return given()
                .get(PATH_ORDER_GET_INGREDIENTS)
                .then()
                .extract().response();
    }

    @Step("Создание заказа")
    public static Response createOrder(String ingredients, String accessToken) {
        String body = format("{\"ingredients\": [\"%s\"]}", ingredients);

        return given()
                .contentType(ContentType.JSON)
                .header("Authorization", accessToken)
                .body(body)
                .post(PATH_ORDER_CREATE)
                .then()
                .extract().response();
    }
}
