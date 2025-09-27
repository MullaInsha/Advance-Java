package homme;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;



public class Student {	
	public Student() {}
	
	Mobile mob;
	
	String name;
	
	
	String email;
	
	
	
	Shine s;
	
	public void test() {
		System.out.println(name+""+email);
		mob.go();
		s.test();
	}

	@Autowired()
	public Student(Mobile mob, @Value(value="insha")String name, @Value(value="huh@hh")String email, @Qualifier(value="check2")Shine s) {
		super();
		this.mob = mob;
		this.name = name;
		this.email = email;
		this.s = s;
	}
	
	
	

	

	
}
