package com.satyam;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

/**
 * Servlet implementation class Repostory
 */
@WebServlet("/Repostory")
public class Repostory extends HttpServlet {
	private static final long serialVersionUID = 1L;


    public Repostory() {
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}


	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		String name = request.getParameter("fullname");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String gender = request.getParameter("gender");
		String course = request.getParameter("course");
		PrintWriter out= response.getWriter();
		out.println("Name: "+name);
		out.println("Email: "+email);
		out.println("password:"+password);
		out.println("gender: "+gender);
		out.println("course: "+course);

		
		
//		System.out.println(name);
//		System.out.println(email);
//		System.out.println(password);
//		System.out.println(gender);
//		System.out.println(course);
		
		try {
	        Class.forName("org.postgresql.Driver");   

	        String url="jdbc:postgresql://localhost:5432/TNP";
	        String uname="postgres";
	        String pass="satyam721";
	        String query = "INSERT INTO Student (name, email,password,gender,course) VALUES (?,?,?,?,?)";

	        Connection con = DriverManager.getConnection(url, uname, pass);   //throws an exception
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setString(1, name);
	        ps.setString(2, email);
	        ps.setString(3, password);
	        ps.setString(4, gender);
	        ps.setString(5, course);
	        
	        
	        int row = ps.executeUpdate();  
	        System.out.println("Successfully inserted "+row+" Row");


	        con.close();
	        System.out.println( "Connection closed");

		}catch(Exception e) {
			System.out.println(e);
		}
		
		
		
	}

}
