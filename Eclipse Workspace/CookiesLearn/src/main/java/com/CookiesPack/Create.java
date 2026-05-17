package com.CookiesPack;

import java.io.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/Create")
public class Create extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public Create() {
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		//Creating a Cookie
		Cookie cookie = new Cookie("username","satyam");
		
		//setting cookie expire(in secounds)
		cookie.setMaxAge(60*60);
		
		//adding cookie to response
		response.addCookie(cookie);
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		
	}



}
