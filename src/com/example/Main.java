package com.example;

import org.springframework.context.ApplicationContext;
<<<<<<< HEAD
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
    	ApplicationContext context = new ClassPathXmlApplicationContext("in/sp/resources/applicationContext.xml");

        Account acc = (Account) context.getBean("account");
        acc.displayDetails();
    }
}
=======
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Item item = context.getBean(Item.class);
        item.displayDetails();
    }
}

>>>>>>> 4d79085 (loaded)
