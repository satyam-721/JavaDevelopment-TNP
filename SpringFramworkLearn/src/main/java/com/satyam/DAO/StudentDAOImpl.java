package com.satyam.DAO;

import com.satyam.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class StudentDAOImpl implements StudentDAO{

    private SessionFactory sessionFactory;

    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }


    @Override
    public void saveStudent(Student s) {

        Session session = sessionFactory.openSession();
        session.beginTransaction();
        System.out.println(session.isOpen());


        session.persist(s);

        session.getTransaction().commit();
        session.close();

    }
}
