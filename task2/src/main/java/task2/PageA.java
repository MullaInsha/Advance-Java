package task2;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/first")

public class PageA extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
		String pass = req.getParameter("pass");
			
		try {	Class.forName("org.postgresql.Driver");
		System.out.println("Driver is loaded");
	} catch (ClassNotFoundException e1) {
		
		e1.printStackTrace();
	}
	try(Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/task?user=postgres&password=root"))
	{
		System.out.println("connection is created");
		
		String sql="INSERT INTO register(name,email,phone,password) values(?,?,?,?)";
		PreparedStatement s=con.prepareStatement(sql);
	
		s.setString(1, name);
		s.setString(2, email);
		s.setString(3, phone);
		s.setString(4, pass);
		int row=s.executeUpdate();

		 resp.setContentType("text/html");
			PrintWriter p=resp.getWriter();
			if(row>0) {
				p.print("registered <br>");
				
				p.print("<a href='login.jsp'>Click here to login</a>");
				
			}

		System.out.println("execution successful");
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}

	}

