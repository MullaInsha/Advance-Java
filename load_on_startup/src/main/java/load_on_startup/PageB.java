package load_on_startup;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value="/second",loadOnStartup=1)
public class PageB extends HttpServlet{
public PageB(){
	System.out.println("In am constructor of pageB");
}
@Override
public void init() throws ServletException{
	System.out.println("Init method of B");
}

@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("Page B trigger");
	}
}
