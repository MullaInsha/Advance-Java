import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/login")
public class pageA extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String user=req.getParameter("un");
	String pass=req.getParameter("pwd");
	
	
	System.out.println(user);
	System.out.println(pass);
	System.out.println("this is page a");
	PrintWriter pw=resp.getWriter();	
	pw.print("<html><body>");
	pw.print("<form action ='pageB'>");
	pw.print("<input type='hidden' name='user' value ="+user+">");
	pw.print("Email : <input type='text' name='email'>");
	pw.print("Phone :<input type='number' name='phone'>");
	pw.print("<input type='submit' name='submit' >");
	pw.print("</form>");
	pw.print("</body></html>");
}
}
