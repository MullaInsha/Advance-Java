import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/pageC")
public class pageC extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
Student st=new Student();
st.setName("insha");
st.setAge(22);

HttpSession session=req.getSession();
session.setAttribute("myStudent",st);

PrintWriter pw=resp.getWriter();	
pw.print("<html><body>");
pw.print("<h1>page C</h1>");
pw.print("</body></html>");

}
}
