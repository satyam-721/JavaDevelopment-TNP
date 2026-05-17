package com.HiddenForm;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/CreateForm")
public class CreateForm extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public CreateForm() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		String user = "Satyam";
		  PrintWriter out = response.getWriter();
		  out.println("<form action= 'Hidden_field_welcome' method='post'>");
			out.println("<input type='hidden' name='username' value='" + user + "'>");
			out.println("<input type='submit' value='go to welcome'>");
			out.println("</form>");
	}


}