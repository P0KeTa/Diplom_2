package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.Order;

import static data.TestData.*;
import static io.restassured.RestAssured.given;

public class OrderSteps {

    @Step("Получение списка заказов")
    public static Response getListOrder() {
        return given()
                .get(PATH_ORDER_GET_INGREDIENTS)
                .then()
                .extract().response();
    }

    @Step("Создание заказа")
    public static Response createOrder(Order order, String accessToken) {
        return given()
                .contentType(ContentType.JSON)
                .header("Authorization", accessToken)
                .body(order)
                .post(PATH_ORDER_CREATE)
                .then()
                .extract().response();
    }
}
