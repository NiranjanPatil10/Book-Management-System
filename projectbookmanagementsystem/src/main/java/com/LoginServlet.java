package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public LoginServlet() {
        super();
        
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		  response.setContentType("text/html");
	        
	        PrintWriter out=response.getWriter();
	        
	       
	        
	        String uname= request.getParameter("first");
	        
	        String upass= request.getParameter("password");
	        
	        
	        
	        if(uname.equals("admin")  && upass.equals("admin")) 
	        	
	        	
	        	response.sendRedirect("addBook.html");
	        
	        else 
	        	out.println("Login fail");
	        
	        	
	        	
	        	
	        
	        	
	        	
		
		
	}

}
