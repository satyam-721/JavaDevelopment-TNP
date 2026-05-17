package com.satyam.Hql;

import com.satyam.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class HQL {
    static SessionFactory factory = HibernateUtil.getFactory();
    static Session session = factory.openSession();
    static Transaction transaction = session.beginTransaction();
    public static void main(String[] args){

//        insertData();
//        fetchAllEmployee();
//        fetchHighSalaryEmployee();
        fetchByName();
//        updateSalary();

        transaction.commit();
        session.close();
        factory.close();

    }

    public static void insertData(){
        Employee e1 = new Employee();
        e1.setName("Rahul Sharma");
        e1.setEmail("rahul.sharma@example.com");
        e1.setSalary(10000);

        Employee e2 = new Employee();
        e2.setName("Priya Verma");
        e2.setEmail("priya.verma@example.com");
        e2.setSalary(30500);

        Employee e3 = new Employee();
        e3.setName("Amit Singh");
        e3.setEmail("amit.singh@example.com");
        e3.setSalary(88130);

        Employee e4 = new Employee();
        e4.setName("Neha Gupta");
        e4.setEmail("neha.gupta@example.com");
        e4.setSalary(70000);

        Employee e5 = new Employee();
        e5.setName("Arjun Mehta");
        e5.setEmail("arjun.mehta@example.com");
        e5.setSalary(12000);

        session.persist(e1);
        session.persist(e2);
        session.persist(e3);
        session.persist(e4);
        session.persist(e5);



    }

    public static void fetchAllEmployee(){

        String hql = "FROM Employee";
        Query<Employee> query = session.createQuery(hql,Employee.class);

        List<Employee> employeeList = query.list();

        for( Employee e: employeeList){
            System.out.println(e);
        }
    }

    public static void fetchHighSalaryEmployee(){
        String hql = "FROM Employee WHERE salary > 60000";

        Query<Employee> query = session.createQuery(hql,Employee.class);
        List<Employee> employeeList = query.list();

        for( Employee e: employeeList){
            System.out.println(e);
        }

    }

    public static void fetchByName(){
        String hql ="FROM Employee where name = :name";
        Query<Employee> query = session.createQuery(hql, Employee.class);

        query.setParameter("name", "Rahul Sharma");

  	    List<Employee> employees =query.list();
  	    System.out.println("IT department Employee");
  	    for (Employee e :employees) {
            System.out.println(e);
        }



    }

    public static void updateSalary(){

        String hql = "UPDATE Employee SET salary = salary + 1000";
        Query query = session.createQuery(hql);

        int rows = query.executeUpdate();

        System.out.println(rows);

    }

    public static void deleteLowSalaryEmployee(){

    }

}
