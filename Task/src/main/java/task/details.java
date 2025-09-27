package task;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/details")
public class details extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	HttpSession session=req.getSession(false);
	Object email=session.getAttribute("Email");
	Object phone=session.getAttribute("Phone");
//	 resp.setContentType("text/html");
//	 PrintWriter p=resp.getWriter();
//	 p.print("<html><body>");
//	 p.print("<h1>Details</h1>");
//	 p.print("<h2>Email:"+email+"</h2>");
//	 p.print("<h2>Phone:"+phone+"</h2>");
//	 p.print("</html></body>");
	req.setAttribute("Email", email);
    req.setAttribute("Phone", phone);
	 RequestDispatcher dispatcher = req.getRequestDispatcher("Details.jsp");
	 dispatcher.forward(req, resp);
//   not working resp.sendRedirect("Details.jsp");
		
}
}
