package com.cts;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import com.cts.persistence.HibernateUtility;

/** Assignment 4 - Criteria API */
public class UseCriteriaApi {
    public static void run() {
        try (Session session = HibernateUtility.getSessionFactory().openSession()) {
            System.out.println("\n===== Assignment 4 - Criteria API =====");
            CriteriaBuilder cb = session.getCriteriaBuilder();

            System.out.println("\n1. All employees");
            CriteriaQuery<Employee> all = cb.createQuery(Employee.class);
            all.select(all.from(Employee.class));
            session.createQuery(all).getResultList().forEach(System.out::println);

            System.out.println("\n2. Salary greater than 50,000");
            CriteriaQuery<Employee> highPaid = cb.createQuery(Employee.class);
            Root<Employee> root = highPaid.from(Employee.class);
            highPaid.select(root).where(cb.gt(root.get("salary"), 50000));
            session.createQuery(highPaid).getResultList().forEach(System.out::println);

            System.out.println("\n3. First name is Priya");
            CriteriaQuery<Employee> byName = cb.createQuery(Employee.class);
            root = byName.from(Employee.class);
            byName.select(root).where(cb.equal(root.get("firstName"), "Priya"));
            session.createQuery(byName).getResultList().forEach(System.out::println);

            System.out.println("\n4. Sorted by salary, descending");
            CriteriaQuery<Employee> sorted = cb.createQuery(Employee.class);
            root = sorted.from(Employee.class);
            sorted.select(root).orderBy(cb.desc(root.get("salary")));
            session.createQuery(sorted).getResultList().forEach(System.out::println);

            System.out.println("\n5. Average salary");
            CriteriaQuery<Double> average = cb.createQuery(Double.class);
            root = average.from(Employee.class);
            average.select(cb.avg(root.get("salary")));
            System.out.println(session.createQuery(average).getSingleResult());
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
