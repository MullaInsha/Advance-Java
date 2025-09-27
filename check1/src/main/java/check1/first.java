package check1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/regform")
public class first  extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String phone=req.getParameter("phno");
		String password=req.getParameter("pwd");
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("lodead");
		} catch (ClassNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		try(Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/rdb?user=postgres&password=root"))
		{
			System.out.println("connection created");
			  // Check if the email already exists
            String checkEmailSQL = "SELECT email FROM detail WHERE email = ?";
            PreparedStatement checkEmailStmt = con.prepareStatement(checkEmailSQL);
            checkEmailStmt.setString(1, email);
            ResultSet rs = checkEmailStmt.executeQuery();

            if (rs.next()) {
                // Email already exists
                resp.sendRedirect("register.jsp?error=Email%20already%20exists");
            } else {
                // Email does not exist, proceed with registration     
         
			String sql1="INSERT INTO detail values(?,?,?,?)";
			PreparedStatement s=con.prepareStatement(sql1);
		
			s.setString(1, name);
			s.setString(2, email);
			s.setString(4, phone);
			s.setString(3, password);
			int row=s.executeUpdate();			

			if(row>0) {

				resp.sendRedirect("login.jsp");
				
			}

		
		} }catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
	
}
