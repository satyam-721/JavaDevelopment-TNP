package com.satyam.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import com.satyam.model.Student;

@WebServlet("/student")
public class StudentController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public StudentController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Student s = new Student();
		s.setMarks(Integer.parseInt(request.getParameter("marks")));
		s.setName(request.getParameter("name"));
		s.setRoll(Integer.parseInt(request.getParameter("roll")));
		
		request.setAttribute("student", s);
		
		RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
		
		rd.forward(request,response);
		
	}

}
