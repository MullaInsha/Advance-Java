import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/validate")
public class include extends HttpServlet {
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String username=req.getParameter("un");
	String password=req.getParameter("pwd");
	
	if(username.equals("admin")&&password.equals("root")) {
		 PrintWriter pw=resp.getWriter();
//		 pw.print("<html><body>");
//		 pw.print("<h1>Login is successful </h1>");
//		 pw.print("</body></html>");
		 RequestDispatcher rd = req.getRequestDispatcher("/code.html");
		 rd.forward(req, resp);
	}
	else {
		 PrintWriter pw=resp.getWriter();
		 pw.print("<html><body>");
		 pw.print("<h1>Incorrect</h1>");
		 pw.print("</body></html>");
		 
		 RequestDispatcher rd = req.getRequestDispatcher("/index.html");
		 rd.include(req, resp);
	}
}
}
