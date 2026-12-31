package com.cts;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.cts.persistence.HibernateUtility;

public class UseEmployee {
    public static void CreateEmployee() {
        Transaction t = null;
        
        try (Session session = HibernateUtility.getSessionFactory().openSession()) {
            // Open a transaction
            t = session.beginTransaction();

            // Create and persist this employee
            Employee emp = new Employee("Monkey D.", "Luffy", 2000.00);
            session.persist(emp);

            // Commit transaction
            t.commit();

            System.out.println("Employee inserted successfully");
        } catch (Exception e ) {
            if(t != null && t.isActive()) {
                t.rollback();
            }
            e.printStackTrace();
        }
    }

    public static List<Employee> getAllEmployees() {
        List<Employee> emps = null;

        try (Session session = HibernateUtility.getSessionFactory().openSession()) {
            // HQL query
            emps = session.createQuery("FROM Employee", Employee.class).list();
            
            emps.stream().forEach(System.out::println);

        } catch (Exception e ) {
            e.printStackTrace();
        }

        return emps;
    }

    public static Employee getByEmployeeId(int id) {
        Employee emp = null;

        try( Session session = HibernateUtility.getSessionFactory().openSession();){
            emp = session.get(Employee.class, id);
            System.out.println(emp);
        } catch(Exception e) {
            e.printStackTrace();
        }

        return emp;
    }

    public static void updateEmployeeById(int id) {
        Transaction t = null;
        
        try (Session session = HibernateUtility.getSessionFactory().openSession()) {
            // Open a transaction
            t = session.beginTransaction();

            Employee emp = session.get(Employee.class, id);
            emp.setFirstName("Jeremiah");
            emp.setLastName("Jones");
            emp.setSalary(210.00);

            // Commit transaction
            t.commit();

            System.out.println("Employee updated successfully");
        } catch (Exception e ) {
            if(t != null && t.isActive()) {
                t.rollback();
            }
            e.printStackTrace();
        }
    }

    public static void deleteEmployeeById(int id) {
        Transaction t = null;
        
        try (Session session = HibernateUtility.getSessionFactory().openSession()) {
            // Open a transaction
            t = session.beginTransaction();

            Employee emp = session.get(Employee.class, id);
            session.delete(emp);

            // Commit transaction
            t.commit();

            System.out.println("Employee deleted successfully");
        } catch (Exception e ) {
            if(t != null && t.isActive()) {
                t.rollback();
            }
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        try {
            // CreateEmployee();
            getAllEmployees();

            // Update test
            // getByEmployeeId(4);
            // updateEmployeeById(4);
            // getByEmployeeId(4);

            // Delete test
            // getByEmployeeId(8);
            // deleteEmployeeById(8);
            // getByEmployeeId(8);

        } finally {
            HibernateUtility.shutdown();
        }
    }
}
