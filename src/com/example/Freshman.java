package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Freshman {
    private String name;

    @Autowired
    @Qualifier("dormRoom2")  // Change/remove based on demo
    private DormRoom room;

    public Freshman() {
        this.name = "John Doe";
    }

    public String getName() {
        return name;
    }

    public DormRoom getRoom() {
        return room;
    }
}
