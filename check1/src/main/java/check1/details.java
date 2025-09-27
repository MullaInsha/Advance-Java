package check1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/details")
public class details extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession hs = req.getSession(false);
		PrintWriter pw=resp.getWriter();
		pw.print("<h3>NAME : " + hs.getAttribute("Name") + "</h3><br>");
		pw.print("<h3>EMAIL : " + hs.getAttribute("Email") + "</h3><br>");
		pw.print("<h3>PHONE NUMBER : " + hs.getAttribute("Phone") + "</h3><br>");
		pw.print("<h3>PASSWORD : " + hs.getAttribute("Password") + "</h3><br>");
	}}