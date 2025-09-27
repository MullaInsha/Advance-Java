package invalidate;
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
	PrintWriter pw=resp.getWriter();	
	if(user.equalsIgnoreCase("admin")&&pass.equalsIgnoreCase("root")) {
		HttpSession hs=req.getSession();
		hs.setAttribute("UserName", user);
		pw.print("<html><body>");
		pw.print("<h1>Session created,login successfully</h1>");
		pw.print("</body></html>");
	}
	else {
		pw.print("<html><body>");
		pw.print("<h1>Wrong username or password</h1>");
		pw.print("</body></html>");
	}
	
	
	
	
	
	
}
}
