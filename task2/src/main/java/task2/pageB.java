package task2;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/second")
public class pageB extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String email = req.getParameter("email");
        String password = req.getParameter("pass");
//        String phone = req.getParameter("phone");
//        System.out.println(phone);
        try {
            Class.forName("org.postgresql.Driver");
            try (Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/task?user=postgres&password=root")) {

                String sql = "SELECT * FROM register WHERE email = ? AND password = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, email);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();
                PrintWriter p=resp.getWriter();
                if (rs.next()) {
                    // Email and password match
                	
                	//just ye 1 line add ki hu validte hone ka baad wali record ka 4th column phone hai isliye
                	String phone=rs.getString(4);
                    HttpSession session = req.getSession();
                    session.setAttribute("userEmail", email);
                    session.setAttribute("userPhone", phone);
                    
                    resp.sendRedirect("home.jsp");
                } else {
                    // Login failed
                    resp.sendRedirect("login.jsp?error=Invalid%20email%20or%20password");
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
	}
}