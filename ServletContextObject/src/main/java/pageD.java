import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/pageD")
public class pageD extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	ServletContext sc=getServletContext();
	Student student=(Student)sc.getAttribute("myStudent");
	
	if(student!=null) {
		System.out.println(student.getName());
		System.out.println(student.getEmail());
		System.out.println("student returned");
	}
	else {
		System.out.println("student does not exist");
	}
	
}
	
}
