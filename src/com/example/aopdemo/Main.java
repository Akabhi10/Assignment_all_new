package com.example.aopdemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("aop-config.xml");

        ShoppingService service = (ShoppingService) context.getBean("shoppingService");

        service.addToCart("Laptop");
        service.makePayment(50000.00);
        service.placeOrder();
    }
}

