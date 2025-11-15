package com.example.coffee.order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.LinkedList;
import java.util.List;

public class CoffeeOrderBoard {

    private static final Logger log = LoggerFactory.getLogger(CoffeeOrderBoard.class);

    private final List<Order> orders = new LinkedList<>();
    private int nextOrderNumber = 1;

    public void add(String customerName) {
        Order order = new Order(nextOrderNumber++, customerName);
        orders.add(order);

        log.info("New order added: {}", order);
    }

    public Order deliver() {
        if (orders.isEmpty()) {
            log.warn("Deliver requested but queue is empty");
            return null;
        }

        Order order = orders.remove(0);
        log.info("Delivered next order: {}", order);
        return order;
    }

    public Order deliver(int number) {
        for (Order order : orders) {
            if (order.getNumber() == number) {
                orders.remove(order);
                log.info("Delivered specific order: {}", order);
                return order;
            }
        }

        log.warn("Order #{} not found", number);
        return null;
    }

    public void draw() {
        System.out.println("Num | Name");
        orders.forEach(o -> System.out.println(o.getNumber() + " | " + o.getName()));
        log.info("Queue displayed: {} orders", orders.size());
    }
}
