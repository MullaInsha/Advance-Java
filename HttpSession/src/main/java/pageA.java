import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/pageA")
public class pageA extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String user=req.getParameter("un");
	String pass=req.getParameter("pwd");
	
	HttpSession hs=req.getSession();
	hs.setAttribute("UserName", user);
	
	PrintWriter pw=resp.getWriter();	
	pw.print("<html><body>");
	pw.print("<h1>"+user+"from page A</h1>");
	pw.print("</body></html>");
	
	
}
}
