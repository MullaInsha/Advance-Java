import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/link")
public class PageB extends HttpServlet {
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
String user=req.getParameter("userName");

PrintWriter pw=resp.getWriter();	
pw.print("<html><body>");
pw.print("<h1>PageB</h1>");
pw.print("<h1>Welcome"+user+"</h1>");
pw.print("</body></html>");
}
}
