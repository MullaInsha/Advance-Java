import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/pageC")
public class pageC extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	Cookie[] cook=req.getCookies();
	
	for (Cookie cookie : cook) {
		if(cookie.getName().equals("pi")) {
			cookie.setValue("3.142");
			resp.addCookie(cookie);
			
			PrintWriter pw=resp.getWriter();	
			pw.print("<html><body>");
			 pw.print("<h1>updated </h1>");
			 pw.print("</body></html>");
		}
	}
}
}
