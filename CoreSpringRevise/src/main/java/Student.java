import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

@Component
public class Student {	
	String name;
	String email;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public void test() {
		System.out.println(name+""+email);
	}
	public void start() {
		System.out.println("starting");
	}
	public void end() {
		System.out.println("ending");
	}
	

	
}
