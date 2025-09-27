import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/calci")
public class Calculate extends HttpServlet {
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
String radius =req.getParameter("radius");
double r=Double.parseDouble(radius);

double result=3.14*r*r;

System.out.println(result);

req.setAttribute("MyResult", result);
RequestDispatcher rd=req.getRequestDispatcher("disp");
rd.forward(req, resp);

}
}
