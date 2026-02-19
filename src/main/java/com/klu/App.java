package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        // Load Spring context
        ApplicationContext context = 
            new ClassPathXmlApplicationContext("applicationContext.xml");

        // Get Student bean
        Student student = (Student) context.getBean("student");

        // Display student details
        student.display();
    }
}
