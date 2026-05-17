package servletPack;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/SerLearn")
public class SerLearn extends HttpServlet {
    private static final long serialVersionUID = 1L;


    public SerLearn() {
        super();
    }


    public void init() {
        System.out.println("Servlet Initialized");
    }


//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        PrintWriter out = response.getWriter();
//        out.println("Hello, Servlet Deployed");
//        response.getWriter().append("Served at: ").append(request.getContextPath());
//    }


    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter out=response.getWriter();
        out.println("<p>SATYAM SAGAR PRASAD</p>");
        doGet(request, response);
    }

    public void destroy(){
        System.out.println("Servlet Destroyed");
    }

}
