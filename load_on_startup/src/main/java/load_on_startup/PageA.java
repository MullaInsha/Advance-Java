package load_on_startup;

import java.io.IOException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value="/first",loadOnStartup=2)
public class PageA extends HttpServlet{
public PageA(){
	System.out.println("I am constructor of pageA");
}
@Override
	public void init(ServletConfig config) throws ServletException {
	
		System.out.println("Init method of A");
	
	}

@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("Page A trigger");
	}
}
