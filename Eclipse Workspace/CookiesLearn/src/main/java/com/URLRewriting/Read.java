package com.URLRewriting;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/welcome")
public class Read extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public Read() {
        super();
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		String user = request.getParameter("username");
		PrintWriter out = response.getWriter();
		
		out.println("Welcome: "+user);
	
	}

}