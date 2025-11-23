package login;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;

import static org.hamcrest.Matchers.equalTo;

public class CourierLoginMethods {

    @Step("Проверка ошибки валидации при логине")
    public void checkLoginValidationError(ValidatableResponse response) {
        response.assertThat()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Step("Проверка ошибки валидации при пароле")
    public void checkPasswordValidationError(ValidatableResponse response) {
        response.assertThat()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

     @Step("Проверка ошибки 'учетная запись не найдена'")
   public void checkLoginNotFoundError(ValidatableResponse response) {
        response.assertThat()
              .statusCode(404)
               .body("message", equalTo("Учетная запись не найдена"));
   }



}