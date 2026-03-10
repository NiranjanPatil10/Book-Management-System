package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.Scanner;



@WebServlet("/AddBookServlet")
public class AddBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public AddBookServlet() {
        super();
        
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		  response.setContentType("text/html");
	        
	        PrintWriter out=response.getWriter();
	        
	       
	        
	        String bname= request.getParameter("bname");
	 
	        
	        int bprice = Integer.parseInt(request.getParameter("bprice"));
	        

	        
	        

	    Connection con=null;
	    PreparedStatement pt=null;
	    ResultSet rs=null;
	    
	    try {
	    	
	    	try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    	
	        con=DriverManager.getConnection("jdbc:mysql://localhost/jdbc_13nov","root","root");
	    
	        if(con==null)
	            System.out.println("Connection not established");
	        else
	            System.out.println("Connection  established");
	        
	      
	        
	        
	        
	        
	         String sql1="insert into book(bname, bprice) values(?,?)";//dynamic query
	            
	       
	         pt=con.prepareStatement(sql1);
	        
	         pt.setString(1, bname);
	         pt.setInt(2, bprice);
	         
	         pt.executeUpdate();
	         
	         
	        response.sendRedirect("ListBookServlet");
	      
	         
	        
	     	    
	    } catch (SQLException e) {
	      
	        e.printStackTrace();
	    }
	    
	    

	}
	}
