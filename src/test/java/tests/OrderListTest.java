package tests;

import order.OrderMethods;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class OrderListTest {

    private OrderMethods methods = new OrderMethods();

    @Before
    public void setUp() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru";
    }

    @Test
    @DisplayName("Получение списка заказов")
    public void getOrdersList() {
        var response = methods.getOrders();
        response.statusCode(200);

        List<Map<String, Object>> orders = response.extract().path("orders");
        assertNotNull("Список заказов не должен быть null", orders);
        assertFalse("Список заказов не должен быть пустым", orders.isEmpty());

    }
}