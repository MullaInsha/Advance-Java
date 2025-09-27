package Car_Engine;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
public static void main(String[] args) {
	ConfigurableApplicationContext c=new ClassPathXmlApplicationContext("ObjectCE.xml");
	Car x = (Car) c.getBean("myCar");
	x.car();
	
	Engine e=(Engine) c.getBean("myEngine");
	e.display();
	
	
}
}
