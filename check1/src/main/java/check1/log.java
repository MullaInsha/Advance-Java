package check1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/logform")
public class log extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        PrintWriter pw = resp.getWriter();

        String phno = req.getParameter("phno"); // Change phno to String
        String pwd = req.getParameter("pwd");

        Connection connection = ConnectionPool.getConnection();

        try {
            PreparedStatement ps = connection.prepareStatement("SELECT * FROM detail WHERE Phone = ? AND Password = ?");
            ps.setString(1, phno); // Use setString to match the varchar type in DB
            ps.setString(2, pwd);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
            	String name=rs.getString("name");
            	String Email=rs.getString("email");
    			String Password=rs.getString("password");
    			String Phone=rs.getString("phone");
                pw.print("<h1 style='color:green'>Login Successfully</h1>");
                HttpSession session=req.getSession();
				session.setAttribute("Email",Email);
				session.setAttribute("Phone", Phone);
				session.setAttribute("Name",name);
				session.setAttribute("Password", Password);
                RequestDispatcher requestDispatcher = req.getRequestDispatcher("homes.jsp");
                requestDispatcher.include(req, resp);
            } else {
                pw.print("<h1 style='color:red'>Phone Number or Password is Invalid</h1>");
                RequestDispatcher requestDispatcher = req.getRequestDispatcher("login.jsp");
                requestDispatcher.include(req, resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
