package Read;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class Hcontroller {
	@RequestMapping("/")
	public String getPage() {
		return "index.jsp";
	}
	@RequestMapping("/first")
	public String welcome(HttpServletRequest req) {
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		
		System.out.println("API  triggered");
		System.out.println(name);
		System.out.println(email);
		return "test.jsp";
	}
	@RequestMapping("/second")
	public ModelAndView go() {
		ModelAndView mv=new ModelAndView("print.jsp");
		mv.addObject("name","Insha");
		mv.addObject("email","insha@gmail");
		return mv;
		
	}
	@RequestMapping("/third")
	public String check(Model model) {
		
		model.addAttribute("name","MInsha");
		model.addAttribute("email","sinsha@gmail");
		return "display.jsp";
		
	}
}
