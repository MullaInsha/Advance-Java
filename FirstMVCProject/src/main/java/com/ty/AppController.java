package com.ty;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class AppController {
	
	@RequestMapping("/first")
	public String getPage() {
//		String name=req.getParameter("name");
//		String email=req.getParameter("email");
		
		System.out.println("API  triggered");
//		System.out.println(name);
//		System.out.println(email);
		return "index.jsp";
	}
}
