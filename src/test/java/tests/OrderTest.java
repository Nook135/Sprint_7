package tests;

import order.Order;
import order.OrderMethods;
import io.restassured.RestAssured;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertNotNull;

@RunWith(Parameterized.class)
public class OrderTest {

    private final String[] color;
    private final String colorName;
    private OrderMethods methods = new OrderMethods();

    public OrderTest(String[] color, String colorName) {
        this.color = color;
        this.colorName = colorName;
    }

    @Before
    public void setUp() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru";
    }

    @Parameterized.Parameters(name = "Тест создания заказа: цвета - {1}")
    public static Object[][] getColorData() {
        return new Object[][] {
                {new String[]{"BLACK"}, "BLACK"},
                {new String[]{"BLACK", "GREY"}, "BLACK и GREY"},
                {new String[]{}, "без цвета"}
        };
    }

    @Test
    public void createOrderWithDifferentColors() {
        Order order = Order.random();
        order.setColor(color);

        var response = methods.create(order);
        response.statusCode(201);
        Integer track = response.extract().path("track");
        assertNotNull("Track не должен быть null", track);
    }
}