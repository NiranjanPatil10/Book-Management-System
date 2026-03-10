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

@WebServlet("/UpdateBookServlet")
public class UpdateBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public UpdateBookServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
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
		    
		        
		        
		        
		        
		        
		         String sql1="Select * from book where id = ?";//dynamic query
		            
		       
		         pt=con.prepareStatement(sql1);
		        
		    
		         pt.setInt(1, bid);
		         
		    rs= pt.executeQuery();
		    
		    
		    
		    
		    if(rs.next())
            {
                out.println("<html><body>");
                out.println("<h1>Update Book</h1>");
                out.println("<form action='UpdateBookServlet' method='post'>");
                out.println("<input type='hidden' name='bookId' value='" + rs.getInt("id") + "'/>");
                out.println("Book Name: <input type='text' name='bname' value='" + rs.getString("bname") + "'/><br/>");
                out.println("Book Price: <input type='text' name='price' value='" + rs.getInt("bprice") + "'/><br/>");
                out.println("<input type='submit' value='Update Book'/>");
                out.println("</form>");
                out.println("</body></html>");
            }
		    
		 
		    
		    
		        
	    	    
		    } catch (SQLException e) {
		        // TODO Auto-generated catch block
		        e.printStackTrace();
		    }
		    
		    

		}
		


	        
	
	
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
			
		
		
		response.setContentType("text/html");
        
        PrintWriter out=response.getWriter();
        
        
        
        String bname = request.getParameter("bname");
        
        int bprice = Integer.parseInt(request.getParameter("price"));
        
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
	    
	        
	        
	        
	        
	        
	         String sql1="update book set  bname=?, bprice=? where id = ?";//dynamic query
	            
	       
	         pt=con.prepareStatement(sql1);
	        
	         pt.setString(1, bname);
	         pt.setInt(2, bprice);
	         pt.setInt(3,bid);
	         
	  
	         
             pt.executeUpdate();
            
            
            response.sendRedirect("ListBookServlet");
            
        }catch(SQLException e)
        {
            e.printStackTrace();
        }
        
        
    
        }
    

}  