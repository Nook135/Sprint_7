package tests;

import courier.Courier;
import courier.CourierMethods;
import login.CourierLoginMethods;
import login.Login;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertNotEquals;

public class CourierLoginTest {
    CourierMethods methods = new CourierMethods();
    CourierLoginMethods loginMethods = new CourierLoginMethods();
    int courierId;

    @Before
    public void setUp() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru";
    }

    @After
    public void dropCourier() {
        if (courierId > 0) {
            methods.delete(courierId);
        }
    }

    @Test
    @DisplayName("Курьер может авторизоваться")
    public void courierCanLogin() {
        var courier = Courier.random();
        ValidatableResponse createResponse = methods.courier(courier);
        methods.checkCreated(createResponse);

        var login = Login.fromCourier(courier);
        ValidatableResponse loginResponse = methods.logIn(login);
        courierId = methods.checkLoggeIn(loginResponse);

        assertNotEquals(0, courierId);
    }

    @Test
    @DisplayName("Нельзя авторизоваться без логина")
    public void cannotLoginWithoutLogin() {
        var loginWithoutLogin = new Login("", "anyPassword");
        ValidatableResponse errorResponse = methods.logIn(loginWithoutLogin);
        loginMethods.checkLoginValidationError(errorResponse);
    }

    @Test
    @DisplayName("Нельзя авторизоваться без пароля")
    public void cannotLoginWithoutPassword() {
        var loginWithoutPassword = new Login("anyLogin", "");
        ValidatableResponse errorResponse = methods.logIn(loginWithoutPassword);
        loginMethods.checkPasswordValidationError(errorResponse);
    }

    @Test
    @DisplayName("Нельзя авторизоваться с неправильным паролем")
    public void cannotLoginWithWrongPassword() {
        var courier = Courier.random();
        methods.courier(courier);
        var correctLogin = Login.fromCourier(courier);
        courierId = methods.logIn(correctLogin).extract().path("id");
        var loginWithWrongPassword = new Login(courier.getLogin(), "wrong_password");
        ValidatableResponse errorResponse = methods.logIn(loginWithWrongPassword);
        loginMethods.checkLoginNotFoundError(errorResponse);
    }

    @Test
    @DisplayName("Нельзя авторизоваться с неправильным логином")
    public void cannotLoginWithWrongLogin() {
        var courier = Courier.random();
        methods.courier(courier);
        var correctLogin = Login.fromCourier(courier);
        courierId = methods.logIn(correctLogin).extract().path("id");
        var loginWithWrongLogin = new Login("wrong_login", courier.getPassword());
        ValidatableResponse errorResponse = methods.logIn(loginWithWrongLogin);
        loginMethods.checkLoginNotFoundError(errorResponse);
    }
    @Test
    @DisplayName("Нельзя авторизоваться под несуществующим пользователем")
    public void cannotLoginWithNonExistentUser() {
        var nonExistentLogin = new Login("nonexistent_user_" + System.currentTimeMillis(), "any_password");
        ValidatableResponse errorResponse = methods.logIn(nonExistentLogin);
        loginMethods.checkLoginNotFoundError(errorResponse);
    }
}