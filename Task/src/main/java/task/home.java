package task;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/home")
public class home extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String email=req.getParameter("email");
	String password=req.getParameter("password");
	try {
		Class.forName("org.postgresql.Driver");
		System.out.println("lodead");
	} catch (ClassNotFoundException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}
	try(Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/task?user=postgres&password=root"))
	{
		System.out.println("connection created");
		
		String sql="select * from register";
		PreparedStatement s=con.prepareStatement(sql);
	
		ResultSet row=s.executeQuery();
		resp.setContentType("text/html");
		PrintWriter p=resp.getWriter();
		int count=0;
		while(row.next()){
			String Email=row.getString("email");
			String Password=row.getString("password");
			String Phone=row.getString("phone");
		
			if(email.equals(Email) && password.equals(Password)) {
				count++;
				System.out.println("found");
				HttpSession session=req.getSession();
				session.setAttribute("Email",Email);
				session.setAttribute("Phone", Phone);
				resp.sendRedirect("Home.jsp");
				
				
				
			}
			
			
		}
		RequestDispatcher r=req.getRequestDispatcher("login.jsp");
		if(count==0) {
			p.print("invalid Entry");
			r.include(req, resp);
		}
		
		 
		
		
		System.out.println("executed");
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	
}
}
