package com.ty;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/third")
public class httpServlet extends HttpServlet {
      protected void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException  {
    	  String user=req.getParameter("username");
    	  String pass=req.getParameter("password");
    	  
    	   PrintWriter p=res.getWriter();
    	   p.print("<html><body>");
    	   p.print("<h1>Details</h1>");
    	   p.print("<h2>"+"username"+user+"</h2>");
    	   p.print("password"+pass);
    	   p.print("</body></html>");
    	  
    	  
      }
      
}
