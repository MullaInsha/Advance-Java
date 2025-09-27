package check1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/edit")
public class update extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("edit_name");
        String email = req.getParameter("edit_email");
        String password = req.getParameter("edit_pass");
        String phone = req.getParameter("edit_phone");

        HttpSession session = req.getSession(false);
        String p=(String) session.getAttribute("Email");
       

        PrintWriter pw = resp.getWriter();

        try (Connection connection = ConnectionPool.getConnection()) {
            PreparedStatement pstm = connection.prepareStatement(
                "UPDATE detail SET name=?, email=?, password=?, phone=? WHERE Email=?"
            );
            pstm.setString(1, name);
            pstm.setString(2, email);
            pstm.setString(3, password); // Assuming there is a "password" column
            pstm.setString(4, phone);
            pstm.setString(5, p);
            
            
            

            int rowsUpdated = pstm.executeUpdate(); // Execute the update
            

            if (rowsUpdated > 0) {
                pw.print("<h1>Details Are Updated</h1>");
                pw.print("<h1>Name: " + name + "</h1>");
                pw.print("<h1>Email: " + email + "</h1>");
                pw.print("<h1>Password: " + password + "</h1>");
                pw.print("<h1>Phone: " + phone + "</h1>");
                RequestDispatcher requestDispatcher = req.getRequestDispatcher("registerc  .jsp");
                requestDispatcher.include(req, resp);
            } else {
                pw.print("<h1>No details were updated. Please check your input.</h1>");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            pw.print("<h1>Error updating details.</h1>");
        }
    }
}
