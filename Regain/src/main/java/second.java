import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/second")
public class second extends HttpServlet{
@Override

protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//	Object name=req.getAttribute("mypass");
	//String name=req.getParameter("userName");
ServletContext d=getServletContext();
Object mine=d.getAttribute("me");
//Object mine=d.getAttribute("me");
System.out.println(mine);
	
	String user=req.getParameter("user");
	PrintWriter p=resp.getWriter();
	//p.print("<h1>name:"+name+"</h1>");
	p.print("<h1>name:"+user+"</h1>");
	
}

}
