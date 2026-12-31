package com.cts;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import com.cts.persistence.HibernateUtility;

public class UseJPQL {
    public static void main(String[] args) {
        try(Session session = HibernateUtility.getSessionFactory().openSession()) {
            /*
            --------------------------
            Example 1 - Select where id
            --------------------------
            */
            String jpql = "SELECT e FROM Employee e WHERE e.id = :id";
            
            Query<Employee> query = session.createQuery(jpql, Employee.class);
            query.setParameter("id", 1);

            Employee emp = query.getSingleResult();

            System.out.println();
            System.out.println(emp);

            /*
            --------------------------
            Example 2 - Salary is greater than 90,000
            --------------------------
            */
            String jpql2 = "SELECT e FROM Employee e WHERE e.salary > :salary";

            Query<Employee> query2 = session.createQuery(jpql2, Employee.class);
            query2.setParameter("salary", 90000.00);

            List<Employee> emps = query2.getResultList();

            System.out.println();
            emps.stream().forEach(System.out::println);
        }
    }
}
