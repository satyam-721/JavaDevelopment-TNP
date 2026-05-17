package com.satyam;


import com.satyam.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main( String[] args ) {
        ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");

        Student s = (Student) context.getBean("stuBean");

        System.out.println(s);


    }
}
