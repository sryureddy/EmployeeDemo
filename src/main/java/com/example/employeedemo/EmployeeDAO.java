package com.example.employeedemo;





import java.util.List;



import org.hibernate.Session;

import org.hibernate.SessionFactory;

import org.hibernate.Transaction;



public class EmployeeDAO {



    private SessionFactory sessionFactory;



    public EmployeeDAO() {

        sessionFactory = Utility.getSessionFactory();

    }



    private Session getSession() {

        return sessionFactory.openSession();

    }



    public void save(Employee s) {

        Session session = getSession();

        Transaction tx = session.beginTransaction();



        session.persist(s);



        tx.commit();

        session.close();

    }



    public List<Employee> findAll() {

        Session session = getSession();



        List<Employee> employees =

                session.createQuery("from Employee", Employee.class).list();



        session.close();



        return employees;

    }



    public Employee findById(int id) {

        Session session = getSession();



        Employee Employee = session.get(Employee.class, id);



        session.close();



        return Employee;

    }



    public void update(Employee s) {

        Session session = getSession();

        Transaction tx = session.beginTransaction();



        session.merge(s);



        tx.commit();

        session.close();

    }



    public void delete(int id) {

        Session session = getSession();

        Transaction tx = session.beginTransaction();



        Employee employee = session.get(Employee.class, id);



        if (employee != null) {

            session.remove(employee);

        }



        tx.commit();

        session.close();

    }

}