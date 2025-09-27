import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class PageA extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String user=req.getParameter("un");
	String pass=req.getParameter("pwd");
	
	PrintWriter pw=resp.getWriter();	
	pw.print("<html><body>");
	pw.print("<h1>PageA</h1>");
	pw.print("<a href=link?userName="+user+">Click here</a>");
	pw.print("</body></html>");
}
}
