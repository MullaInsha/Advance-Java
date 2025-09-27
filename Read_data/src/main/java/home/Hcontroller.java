package home;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class Hcontroller {
	@RequestMapping("/first")
	public String getPage() {
		System.out.println("shdhsa");
		return "demo.jsp";
	}
}
