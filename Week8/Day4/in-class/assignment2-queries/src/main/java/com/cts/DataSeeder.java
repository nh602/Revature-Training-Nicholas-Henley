package com.cts;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.cts.persistence.HibernateUtility;

/** Adds sample employees, only when the table is empty, so reruns never duplicate rows. */
public class DataSeeder {
    public static void seed() {
        try (Session session = HibernateUtility.getSessionFactory().openSession()) {
            long count = session.createQuery("SELECT COUNT(e) FROM Employee e", Long.class).uniqueResult();
            if (count > 0) {
                return;
            }

            Transaction t = session.beginTransaction();
            try {
                session.save(new Employee("Rahul", "Sharma", 45000));
                session.save(new Employee("Priya", "Patel", 72000));
                session.save(new Employee("Amit", "Verma", 30000));
                session.save(new Employee("Anjali", "Sharma", 60000));
                session.save(new Employee("Vikram", "Singh", 50000));
                session.save(new Employee("Sneha", "Reddy", 28000));
                session.save(new Employee("Arjun", "Nair", 40000));
                t.commit();
            } catch (RuntimeException e) {
                t.rollback();
                throw e;
            }
        }
    }
}
