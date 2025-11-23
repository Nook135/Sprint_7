package tests;
import courier.CourierMethods;
import login.Login;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import courier.Courier;
import static org.junit.Assert.assertNotEquals;


public class CourierTest {
      CourierMethods methods = new CourierMethods();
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
    @DisplayName("Успешное создание курьера")
    public void courier() {

        var courier = Courier.random();
        ValidatableResponse createResponse = methods.courier(courier);
        methods.checkCreated(createResponse);

        var login = Login.fromCourier(courier);
        ValidatableResponse loginResponse = methods.logIn(login);
        courierId = methods.checkLoggeIn(loginResponse);

        assertNotEquals(0, courierId);
    }
    @Test
    @DisplayName("Нельзя создать двух одинаковых курьеров")
    public void cannotCreateDuplicateCourier() {

        var courier = Courier.random();
        ValidatableResponse firstCreate = methods.courier(courier);
        methods.checkCreated(firstCreate);

        var login = Login.fromCourier(courier);
        ValidatableResponse loginResponse = methods.logIn(login);
        courierId = loginResponse.extract().path("id");

        ValidatableResponse secondCreate = methods.courier(courier);
        methods.checkDuplicateError(secondCreate);
    }

    @Test
    @DisplayName("Нельзя создать курьера без логина")
    public void cannotCreateCourierWithoutLogin() {
        var courier = new Courier("", "SmthPassword", "FirstName");
        ValidatableResponse response = methods.courier(courier);
        methods.checkRequiredFieldsError(response);
    }

    @Test
    @DisplayName("Нельзя создать курьера без пароля")
    public void cannotCreateCourierWithoutPassword() {
        var courier = new Courier("SmthLogin", "", "FirstName");
        ValidatableResponse response = methods.courier(courier);
        methods.checkRequiredFieldsError(response);
    }
}
