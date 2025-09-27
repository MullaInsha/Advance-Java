import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/pageA")
public class pageA extends HttpServlet {
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

	Cookie cook=new Cookie("pi","3.14");
	resp.addCookie(cook);	
	PrintWriter pw=resp.getWriter();	
	pw.print("<html><body>");
	pw.print("<h1>creatred </h1>");
	pw.print("</body></html>");
}




}

//browser
//setting
//privacy and security
//third party cookie
//see all site data and permission
//search local host
