package order;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import static io.restassured.RestAssured.given;

public class OrderMethods {

    @Step("Создание заказа")
    public ValidatableResponse create(Order order) {
        return given().log().all()
                .contentType("application/json")
                .body(order)
                .when()
                .post("/api/v1/orders")
                .then().log().all();
    }

    @Step("Проверка что заказ создан и возвращен track")
    public void checkOrderCreated(ValidatableResponse response) {
        response.statusCode(201);
        Integer track = response.extract().path("track");
        assert track != null : "Track не должен быть null";
    }

    @Step("Получение списка заказов")
    public ValidatableResponse getOrders() {
        return given().log().all()
                .when()
                .get("/api/v1/orders")
                .then().log().all();
    }
}