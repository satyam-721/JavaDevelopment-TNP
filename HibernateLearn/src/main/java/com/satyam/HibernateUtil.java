package com.satyam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    //Optional: But use to easily create a session factory 


    private static SessionFactory factory;

    static{
        System.out.println("Session Factory Created");
        factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

    }

    public static SessionFactory getFactory(){
        return factory;
    }

    public static void shutDown(){
        if (factory != null){
            factory.close();
        }
    }


}
