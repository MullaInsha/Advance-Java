package load_on_startup;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value="/third",loadOnStartup=3)
public class PageC extends HttpServlet{
public PageC(){
	System.out.println("In am constructor of pageC");
}
@Override
public void init() throws ServletException{
	System.out.println("Init method of PageC");
}

@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("Page C trigger");
	}
}
