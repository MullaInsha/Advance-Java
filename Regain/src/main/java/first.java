import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/first")
public class first extends HttpServlet{
@Override

protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String name=req.getParameter("name");
	String pass=req.getParameter("pass");
	
//	ServletConfig s=getServletConfig();
//	s.getInitParameter(name);
	ServletContext s=getServletContext();
	s.setAttribute("me", "insha");
	
	  
	//req.setAttribute("mypass", pass);
//	RequestDispatcher rd=req.getRequestDispatcher("/second");
//	rd.include(req, resp);
	PrintWriter p=resp.getWriter();
//	p.print("<h1>name:"+name+"</h1>");
	p.print("<html><body>");
	p.print("<form action='second'>");
	p.print("<input type='hidden' name='user' value="+name+">" );
	//p.print("<input type='hidden' name='user' value ="+user+">");
	p.print("<button>submit</button>");
	p.print("</form>");
	p.print("</body></html>");
	//p.print("<a href=second?userName="+name+">click here</a>");
	//p.print("<h1>pass:"+pass+"</h1>");
//	resp.sendRedirect("second");
//	
}
}
