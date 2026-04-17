package com.food;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    @BeforeEach
    public void setup() {
        OrderApp.orders.clear();
        OrderApp.orderId = 1;
    }

    @Test
    public void testOrderPlacementSuccess() {
        String result = OrderApp.placeOrder("Pizza");
        assertTrue(result.contains("SUCCESS"));
    }

    @Test
    public void testOrderPlacementFailure() {
        String result = OrderApp.placeOrder("");
        assertTrue(result.contains("ERROR"));
    }

    @Test
    public void testOrderProcessSuccess() {
        OrderApp.placeOrder("Burger");
        String result = OrderApp.processOrder(1);
        assertTrue(result.contains("PROCESSED"));
    }

    @Test
    public void testOrderProcessFailure() {
        String result = OrderApp.processOrder(99);
        assertTrue(result.contains("FAILURE"));
    }
}