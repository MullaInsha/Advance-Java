package com.ty;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.Servlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class Register extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String name=req.getParameter("user_name");
		String email=req.getParameter("user_email");
		String phone=req.getParameter("user_phone");
		
		
		System.out.println("details");
		System.out.println("name"+name);
		System.out.println("email"+email);
		System.out.println("phone"+phone);
		
		
		 PrintWriter r=res.getWriter();
		 r.print("<html><body>");
		 r.print("<h1>User Details are here</h1>");
		 r.print("<h2>Name:"+name+"</h2>");
		 r.print("<h2>Email:"+email+"</h2>");
		 r.print("<h2>Phone:"+phone+"</h2>");
		 r.print("</html></body>");
		
		
	}

}
