package com;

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
import java.sql.ResultSet;
import java.sql.SQLException;


@WebServlet("/DeleteBookServlet")
public class DeleteBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public DeleteBookServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		  response.setContentType("text/html");
	        
	        PrintWriter out=response.getWriter();
	        
	        
	        
	        int bid = Integer.parseInt(request.getParameter("bookId"));
	        
	        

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
		        
		      
		        
		        
		        
		        
		         String sql1="delete from  book where id = ?";//dynamic query
		            
		       
		         pt=con.prepareStatement(sql1);
		        
		    
		         pt.setInt(1, bid);
		         
		         pt.executeUpdate();
		         
		         
		        response.sendRedirect("ListBookServlet");
		      
		         
		        
	    	    
		    } catch (SQLException e) {
		        // TODO Auto-generated catch block
		        e.printStackTrace();
		    }
		    
		    

		}
		


	        
		
	}


