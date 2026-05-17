package com.URLRewriting;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/loginUrl")
public class CreateUrl extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public CreateUrl() {
        super();
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  String user = "satyam";
		  PrintWriter out = response.getWriter();
		  out.println("<a href = 'welcome?username=" + user +"'>Go to Welcome page</a>");
	}

}





//////////     WHAT IS ENCODE URL