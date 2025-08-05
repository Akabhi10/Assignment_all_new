package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("         AUTOWIRED ANNOTATION DEMO   ");
        System.out.println("======================================");
        System.out.println("Options:");
        System.out.println("1. Autowired");
        System.out.println("2. Autowired with Qualifier");
        System.out.print("Select option: ");
        int option = sc.nextInt();

        ApplicationContext context = new AnnotationConfigApplicationContext(Aconfig.class);
        Freshman student = context.getBean(Freshman.class);

        System.out.println("\nStudent Name: " + student.getName());
        System.out.println("Room Location: " + student.getRoom().getLocation());
    }
}
