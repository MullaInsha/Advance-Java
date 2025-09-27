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
	Student st=(Student) hs.getAttribute("myStudent");
	
	PrintWriter pw=resp.getWriter();	
	pw.print("<html><body>");
	pw.print("<h1>page D</h1>");
	pw.print("<h1>"+st.getName()+st.getAge()+"</h1>");
	pw.print("</body></html>");
}
}
