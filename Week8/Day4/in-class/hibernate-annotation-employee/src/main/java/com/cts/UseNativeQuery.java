package com.cts;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;

import com.cts.persistence.HibernateUtility;

public class UseNativeQuery {
    private static void getAllEmployees() {
        try (Session session = HibernateUtility.getSessionFactory().openSession();) {
            String sql = "SELECT * FROM EMPLOYEE1";             // Fill with your table name
            NativeQuery<Employee> nq = session.createNativeQuery(sql, Employee.class);

            List<Employee> emps = nq.getResultList();

            System.out.println();
            emps.stream().forEach(System.out::println);
            System.out.println();
        } 
        finally {
            HibernateUtility.shutdown();
        }
    }

    private static void insertEmployee() {
        Transaction t = null;

        try (Session session = HibernateUtility.getSessionFactory().openSession();) {
            // Fill with your table name i.e. EMPLOYEE1
            String sql = "INSERT INTO EMPLOYEE1 (firstName, lastName, salary) VALUES (?, ?, ?)";             
            
            // Create a transaction
            t = session.beginTransaction();

            NativeQuery<Employee> nq = session.createNativeQuery(sql, Employee.class);
            nq.setParameter(1, "Valencia");
            nq.setParameter(2, "Rodriguez");
            nq.setParameter(3, 93200);

            int rowsInserted = nq.executeUpdate();

            System.out.println();
            System.out.println("Rows Inserted: " + rowsInserted);
            System.out.println();

            t.commit();
        } catch(RuntimeException e) {
            if(t != null && t.isActive()) {
                t.rollback();
            }
            throw e;
        } 
        finally {
            HibernateUtility.shutdown();
        }
    }

    public static void main(String[] args) {
        getAllEmployees();
        insertEmployee();
        getAllEmployees();
    }
}
