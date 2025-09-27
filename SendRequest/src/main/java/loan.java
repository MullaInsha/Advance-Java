import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/first")
public class loan extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String type=req.getParameter("loan-type");
			 PrintWriter pw=resp.getWriter();
	
	if(type.equalsIgnoreCase("home")) {
		 pw.print("<html><body>");
		 pw.print("<h1>Home Loan </h1>");
		 pw.print("</body></html>");
	}else if(type.equalsIgnoreCase("Car")) {
		 pw.print("<html><body>");
		 pw.print("<h1>Car Loan</h1>");
		 pw.print("</body></html>");
	}else if(type.equalsIgnoreCase("education")) {
		 pw.print("<html><body>");
		 pw.print("<h1>Education Loan </h1>");
		 pw.print("</body></html>");
	}
	else {
		//resp.sendRedirect("https://en.wikipedia.org/wiki/Bank");
		resp.sendRedirect("mis");			 
			 
	}
}
}
