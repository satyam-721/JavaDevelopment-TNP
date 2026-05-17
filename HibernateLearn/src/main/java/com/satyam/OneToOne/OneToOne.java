package com.satyam.OneToOne;

import com.satyam.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class OneToOne {
    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        Id_Card idCard = new Id_Card();
        idCard.setCardNumber("SATYAM721");

        Student stu = new Student();
        stu.setName("Satyam");
        stu.setIdCard(idCard);

        session.persist(idCard);
        session.persist(stu);

        transaction.commit();
        session.close();
        factory.close();


    }

}
