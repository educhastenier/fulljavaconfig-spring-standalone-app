package org.example;

import org.springframework.stereotype.Component;

@Component
public class Manager implements Employee {

    MyService myService;

    public Manager(MyService myService) {
        this.myService = myService;
    }

    public void doWork() {
        myService.performService();
    }
}