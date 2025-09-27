package invalidate;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/pageD")
public class PageD extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	HttpSession hs=req.getSession();
	PrintWriter pw=resp.getWriter();	
	if(hs!=null) {
		hs.invalidate();
		pw.print("<html><body>");
		pw.print("<h1>Logged out successfully</h1>");	
		pw.print("</body></html>");
	}
	else {
		pw.print("<html><body>");
		pw.print("<h1>Login to log out</h1>");		
		pw.print("</body></html>");
	}
	
	
	
	
}
}
;