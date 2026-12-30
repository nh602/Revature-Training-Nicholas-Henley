package com.cts;

import com.cts.entity.Employee;
import com.cts.entity.Person;
import com.cts.entity.Student;
import com.cts.persistence.JpaUtility;

import java.math.BigDecimal;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

public class Main {
    public static void main(String[] args) {
        EntityManager em = JpaUtility.getEntityManager();

        Person person1 = new Person();
        person1.setGender("male");
        person1.setName("John");

        Employee employee1 = new Employee();
        employee1.setSalary(50000.00);
        employee1.setBonus(BigDecimal.valueOf(50000));
        employee1.setDeptName("IT");
        employee1.setEmail("john@example.com");
        employee1.setGender("female");
        employee1.setName("Bella");

        Student student1 = new Student();
        student1.setSchoolName("Best School");
        student1.setFee(98765.00f);
        student1.setSectionName("Section 1");
        student1.setName("Rob");
        student1.setGender("Male");

        em.createQuery("FROM Person", Person.class).getResultList()
            .stream().forEach(System.out::println);
        
        // EntityTransaction t = em.getTransaction();
        // t.begin();

        // em.persist(person1);
        // em.persist(student1);
        // em.persist(employee1);

        // t.commit();

        JpaUtility.shutdown();
    }
}
