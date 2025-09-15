package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Main application class to demonstrate Spring bootstrap with full java configuration (without XML).
 * (and also basic Spring Dependency Injection)
 */
public class App {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.scan("org.example");
        context.refresh();
        context.getBean(Employee.class).doWork();
        context.close();
    }
}
