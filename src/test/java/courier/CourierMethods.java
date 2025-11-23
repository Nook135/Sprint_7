package courier;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import login.Login;

import java.net.HttpURLConnection;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CourierMethods {
    @Step ("проверка что курьер залогинился")
    public Integer checkLoggeIn(ValidatableResponse loginResponse) {
        return loginResponse
                .assertThat()
                .statusCode(HttpURLConnection.HTTP_OK)
                .extract()
                .path("id");
    }
    @Step ("проверка что курьер создался")
    public boolean checkCreated(ValidatableResponse createResponse) {
        boolean created = createResponse
                        .assertThat()
                        .statusCode(HttpURLConnection.HTTP_CREATED)
                        .extract()
                        .path("ok");
        return created;
    }

    @Step("Логин курьера в системе")
    public ValidatableResponse logIn(Login login) {
        return given().log().all()
                .contentType(ContentType.JSON)
                .body(login)
                .when()
                .post("api/v1/courier/login")
                .then().log().all();
    }

    @Step("Создание курьера")
    public ValidatableResponse courier(Courier courier) {
        return given().log().all()
                .contentType(ContentType.JSON)
                .body(courier)
                .when()
                .post("api/v1/courier")
                .then().log().all();
    }

    @Step("удаление курьера")
    public ValidatableResponse delete(int courierId) {
        return given().log().all()
                .contentType(ContentType.JSON)
                .body(Map.of("id", courierId))
                .when()
                .delete("api/v1/courier/" + courierId)
                .then().log().all();
    }

    @Step("Проверка ошибки при создании дубликата курьера")
    public void checkDuplicateError(ValidatableResponse response) {
        response.assertThat()
                .statusCode(409) // 409 Conflict
                .body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @Step("Проверка ошибки при отсутствии обязательных полей")
    public void checkRequiredFieldsError(ValidatableResponse response) {
        response.assertThat()
                .statusCode(400) // Bad Request
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }
}
