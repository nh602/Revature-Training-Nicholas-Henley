package com.cts;

import org.hibernate.Session;

import com.cts.persistence.HibernateUtility;

/** Assignment 1 - HQL */
public class UseHQL {
    public static void run() {
        try (Session session = HibernateUtility.getSessionFactory().openSession()) {
            System.out.println("\n===== Assignment 1 - HQL =====");

            System.out.println("\n1. All employees");
            session.createQuery("FROM Employee", Employee.class)
                    .list()
                    .forEach(System.out::println);

            System.out.println("\n2. Salary greater than 40,000");
            session.createQuery("FROM Employee WHERE salary > :salary", Employee.class)
                    .setParameter("salary", 40000.0)
                    .list()
                    .forEach(System.out::println);

            System.out.println("\n3. First name is Rahul");
            session.createQuery("FROM Employee WHERE firstName = :firstName", Employee.class)
                    .setParameter("firstName", "Rahul")
                    .list()
                    .forEach(System.out::println);

            System.out.println("\n4. Sorted by salary, descending");
            session.createQuery("FROM Employee ORDER BY salary DESC", Employee.class)
                    .list()
                    .forEach(System.out::println);

            System.out.println("\n5. Salary aggregation");
            Object[] result = session.createQuery(
                    "SELECT MAX(salary), MIN(salary), AVG(salary) FROM Employee", Object[].class)
                    .uniqueResult();
            System.out.println("Max: " + result[0] + ", Min: " + result[1] + ", Average: " + result[2]);
        }
    }

    public static void main(String[] args) {
        try {
            DataSeeder.seed();
            run();
        } finally {
            HibernateUtility.shutdown();
        }
    }
}
