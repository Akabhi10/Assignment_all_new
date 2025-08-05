package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
    	ApplicationContext context = new ClassPathXmlApplicationContext("in/sp/resources/applicationContext.xml");

        Account acc = (Account) context.getBean("account");
        acc.displayDetails();
    }
}
