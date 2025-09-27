package check1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/delete")
public class delete extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession hs = req.getSession(false);
		String phno = (String) hs.getAttribute("Phone");
		PrintWriter pw = resp.getWriter();
		
		try (Connection connection = ConnectionPool.getConnection()) {
		
			PreparedStatement stm = connection.prepareStatement("DELETE FROM detail WHERE phone = ?");
			stm.setString(1, phno); 
			
			int rowsAffected = stm.executeUpdate(); // Execute the delete query

			// Check if any rows were deleted
			if (rowsAffected > 0) {
				pw.print("<h1>Details are Deleted</h1>");
			} else {
				pw.print("<h1>No details found to delete.</h1>");
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
