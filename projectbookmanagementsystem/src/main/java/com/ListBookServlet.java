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


@WebServlet("/ListBookServlet")
public class ListBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public ListBookServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		  response.setContentType("text/html");
          
          PrintWriter out=response.getWriter();
          
      
          Connection con=null;
          PreparedStatement pt=null;
          ResultSet rs=null;
          
          
          try {
              Class.forName("com.mysql.cj.jdbc.Driver");
          } catch (ClassNotFoundException e) {
              // TODO Auto-generated catch block
              e.printStackTrace();
          }
          
          try {
              con=DriverManager.getConnection("jdbc:mysql://localhost/jdbc_13nov","root","root");
          
          
           String sql="select * from book";//dynamic query
              
           pt=con.prepareStatement(sql);
           
           
           rs=pt.executeQuery();
          
           out.println("<html><body>");
           out.println("<h1>Book Information</h1>");
           
           out.println("<table border='1'> <tr> <th>Book Id</th> <th>Book Name</th> <th>Book Price</th> <th>Action</th> </tr>");

           
           while(rs.next())
           {
               int bookId= rs.getInt(1);
               
              out.println("<tr>");
              
              out.println("<td>"+rs.getInt(1)+"</td>");
              out.println("<td>"+rs.getString(2)+"</td>");
              out.println("<td>"+rs.getInt(3)+"</td>");
              
              
              
              out.println("<td>");
              
              out.println(" <form action='DeleteBookServlet' method='post' style='display:inline;'>");
              out.println("<input type='hidden' name='bookId' value='" + bookId + "'/>");
              out.println("<input type='submit' value='Delete'/>");
              out.println("</form>");
              
              out.println(" <form action='UpdateBookServlet' method='get' style='display:inline;'>");
              out.println("<input type='hidden' name='bookId' value='" + bookId + "'/>");
              out.println("<input type='submit' value='Update'/>");
              out.println("</form>");
              
              out.println("</td>");
            
              
              out.println("</tr>");
           }
           
           
           out.println("</table>");            
           
           out.println("</body></html>");

           
           
           
          } catch (SQLException e) {
              // TODO Auto-generated catch block
              e.printStackTrace();
          }
          
  
  }      


		
	}


