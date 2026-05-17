package com.satyam.Project;


import com.satyam.DAO.StudentDAO;
import com.satyam.DAO.StudentDAOImpl;
import com.satyam.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class HibernateSpringProject {
    public static void main( String[] args ) {
        ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");

        Student s =new Student();
        s.setName("satyam");

        System.out.println(s);

        StudentDAO studao = (StudentDAO) context.getBean("studao");
        studao.saveStudent(s);


    }
}
