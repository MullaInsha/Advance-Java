import java.io.IOException;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/pageB")
public class PageB extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
   ServletContext con=getServletContext();
   
   String url=con.getInitParameter("url");
   String username=con.getInitParameter("user");
   String password=con.getInitParameter("password");
   
   System.out.println(url);
   System.out.println(username);
   System.out.println(password);
}
}
