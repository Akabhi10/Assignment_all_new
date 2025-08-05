package com.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.example")
public class Aconfig {

    @Bean
    public DormRoom dormRoom1() {
        return new DormRoom(101, "Alpha Building");
    }

    @Bean
    public DormRoom dormRoom2() {
        return new DormRoom(102, "Beta Building");
    }
}
