package com.ty;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class FirstGenericServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("it is a generic servelet");
	 PrintWriter r=res.getWriter();
	 r.print("<html><body>");
	 r.print("<h1>triggered</h1>");
	 r.print("</html></body>");
	
		
	}

}
