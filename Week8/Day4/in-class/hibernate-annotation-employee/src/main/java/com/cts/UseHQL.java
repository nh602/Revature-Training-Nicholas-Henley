package com.cts;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.cts.persistence.HibernateUtility;

public class UseHQL {
    public static void main(String[] args) {
        try (Session session = HibernateUtility.getSessionFactory().openSession();) {
            String hql = "FROM  Employee";

            Query<Employee> q = session.createQuery(hql, Employee.class);
            
            List<Employee> emps = q.list();

            emps.stream().forEach(System.out::println);

            // Find employee by id=4
            int eId = 4;
            hql = "FROM Employee WHERE id = :eId";

            q = session.createQuery(hql, Employee.class);
            q.setParameter("eId", eId);
            Employee e4 = q.uniqueResult();

            System.out.println();
            System.out.println(e4);

            // Find employee where id = 7 and salary = 2000
            hql = "FROM Employee WHERE id = :eId AND salary = :eSalary";
            double eSalary = 2000;
            eId = 7;

            q = session.createQuery(hql, Employee.class);
            q.setParameter("eId", eId);
            q.setParameter("eSalary", eSalary);
            Employee e7 = q.uniqueResult();

            System.out.println();
            System.out.println(e7);
        } finally { HibernateUtility.shutdown(); }
    }
}
