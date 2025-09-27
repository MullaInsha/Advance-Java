import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/pageC")
public class pageC extends HttpServlet {
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	Student student=new Student();
	student.setName("samiha");
	student.setEmail("samiha@gmail.com");
	
	
	ServletContext sc=getServletContext();
	sc.setAttribute("myStudent", student);
	
	System.out.println("Student is created and added to servletContext");
	
	
}
}
