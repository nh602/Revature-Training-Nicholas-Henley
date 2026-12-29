package com.cts;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cts.beans.Employee;

public class App {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context = 
            new ClassPathXmlApplicationContext("applicationContext.xml");

        Employee e1 = context.getBean( "emp1", Employee.class);
        Employee e2 = context.getBean("emp1", Employee.class);

        e1.display();
        System.out.println(e1);
        
        e2.display();
        System.out.println(e2);

        context.close();
    }
}
