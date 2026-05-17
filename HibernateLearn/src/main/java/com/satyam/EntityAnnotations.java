package com.satyam;

import com.satyam.model.Computer;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class EntityAnnotations {
    public static void main(String[] args){

        Session session = HibernateUtil.getFactory().openSession();
        Transaction transaction  = session.beginTransaction();

        Computer com1 = new Computer();
        com1.setName("Asus");
        com1.setModel("vivoBook3");
        com1.setPrice(25000);


        session.persist(com1);

        transaction.commit();
        session.close();

        System.out.println("Data Inserted Successfully");



    }
}
