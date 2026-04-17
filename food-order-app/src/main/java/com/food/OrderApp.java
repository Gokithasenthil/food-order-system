package com.food;

import java.util.HashMap;
import java.util.Map;

public class OrderApp {

    static Map<Integer, String> orders = new HashMap<>();
    static int orderId = 1;

    public static String placeOrder(String item) {
        if (item == null || item.isEmpty()) {
            return "ERROR: Item cannot be empty";
        }
        orders.put(orderId++, item);
        return "SUCCESS: Order placed for " + item;
    }

    public static String processOrder(int id) {
        if (!orders.containsKey(id)) {
            return "FAILURE: Order ID " + id + " not found";
        }
        String item = orders.remove(id);
        return "PROCESSED: " + item + " delivered successfully";
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Food Order System Started...");
        System.out.println(placeOrder("Pizza"));
        System.out.println(placeOrder("Burger"));
        System.out.println(processOrder(1));
        System.out.println(processOrder(5));
        while (true) {
            Thread.sleep(5000);
            System.out.println("Food Order System Running...");
        }
    }
}