package com.CookiesPack;

import java.io.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/Read")
public class Read extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public Read() {
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		//Getting saved  Cookie
		Cookie[] cookie = request.getCookies();
		
		PrintWriter out = response.getWriter();
		if(cookie != null) {
			for (Cookie c : cookie) {
				out.println("Name: "+c.getName());
				out.println("Value: "+c.getValue());
			}
		}
		else {
			out.println("No cookies Found");
		}
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		
	}



}
