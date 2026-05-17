package com.satyam;


import com.satyam.model.Users;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class App
{
    public static void main( String[] args )
    {
        Session session = HibernateUtil.getFactory().openSession();

        Transaction transaction  = session.beginTransaction();

        Users u1 = new Users();
        u1.setId(1);
        u1.setName("ExampleName");
        u1.setEmail("example123@gmail.com");

        Users u2 = new Users();
        u2.setId(2);
        u2.setName("satyam");
        u2.setEmail("satyam@example.com");

        session.persist(u1);                       //this save the data
        session.persist(u2);

        transaction.commit();
        session.close();

        System.out.println("Data Inserted Successfully");
    }
}
