package com.cts;

import org.hibernate.Session;

import com.cts.persistence.HibernateUtility;

/** Assignment 2 - Native SQL */
public class UseNativeQuery {
    public static void run() {
        try (Session session = HibernateUtility.getSessionFactory().openSession()) {
            System.out.println("\n===== Assignment 2 - Native SQL =====");

            System.out.println("\n1. All employees");
            session.createNativeQuery("SELECT * FROM Employee_JPA1", Employee.class)
                    .getResultList()
                    .forEach(System.out::println);

            System.out.println("\n2. Salary greater than 50,000");
            session.createNativeQuery("SELECT * FROM Employee_JPA1 WHERE salary > :salary", Employee.class)
                    .setParameter("salary", 50000.0)
                    .getResultList()
                    .forEach(System.out::println);

            System.out.println("\n3. Last name is Sharma");
            session.createNativeQuery("SELECT * FROM Employee_JPA1 WHERE lastName = :lastName", Employee.class)
                    .setParameter("lastName", "Sharma")
                    .getResultList()
                    .forEach(System.out::println);

            System.out.println("\n4. Sorted by salary, ascending");
            session.createNativeQuery("SELECT * FROM Employee_JPA1 ORDER BY salary ASC", Employee.class)
                    .getResultList()
                    .forEach(System.out::println);

            System.out.println("\n5. Salary aggregation");
            Object[] result = (Object[]) session
                    .createNativeQuery("SELECT SUM(salary), AVG(salary) FROM Employee_JPA1")
                    .getSingleResult();
            System.out.println("Total: " + result[0] + ", Average: " + result[1]);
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
