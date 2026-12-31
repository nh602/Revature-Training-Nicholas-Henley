package com.cts;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

import com.cts.persistence.HibernateUtility;
import com.cts.persistence.JpaUtility;

/** Assignment 3 - JPQL */
public class UseJPQL {
    public static void run() {
        EntityManagerFactory emf = JpaUtility.createEntityManagerFactory();
        EntityManager em = emf.createEntityManager();
        try {
            System.out.println("\n===== Assignment 3 - JPQL =====");

            System.out.println("\n1. All employees");
            em.createQuery("SELECT e FROM Employee e", Employee.class)
                    .getResultList()
                    .forEach(System.out::println);

            System.out.println("\n2. Salary between 30,000 and 60,000");
            em.createQuery("SELECT e FROM Employee e WHERE e.salary BETWEEN :min AND :max", Employee.class)
                    .setParameter("min", 30000.0)
                    .setParameter("max", 60000.0)
                    .getResultList()
                    .forEach(System.out::println);

            System.out.println("\n3. First name starts with A");
            em.createQuery("SELECT e FROM Employee e WHERE e.firstName LIKE :prefix", Employee.class)
                    .setParameter("prefix", "A%")
                    .getResultList()
                    .forEach(System.out::println);

            System.out.println("\n4. Employee count");
            System.out.println(em.createQuery("SELECT COUNT(e) FROM Employee e", Long.class)
                    .getSingleResult());

            System.out.println("\n5. First name and salary only");
            em.createQuery("SELECT e.firstName, e.salary FROM Employee e", Object[].class)
                    .getResultList()
                    .forEach(row -> System.out.println(row[0] + " - " + row[1]));
        } finally {
            em.close();
            emf.close();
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
