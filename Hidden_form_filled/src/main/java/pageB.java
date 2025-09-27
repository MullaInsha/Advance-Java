import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/pageB")
public class pageB extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


	String user=req.getParameter("user");
	String Email=req.getParameter("email");
	String Phone =req.getParameter("phone");
			
			System.out.println(user);
		System.out.println(Email);
		System.out.println(Phone);
			System.out.println("this is page b");
			
	
			PrintWriter pw=resp.getWriter();	
			pw.print("<html><body>");
			pw.print("<h1>"+user+"welcome to page b</h1>");
			pw.print("</body></html>");
}
	

}
