package inject;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {
public static void main(String[] args) {
	ConfigurableApplicationContext cac1=new ClassPathXmlApplicationContext("inject.xml");
	Car c=(Car) cac1.getBean("myCar");
	c.detail();
	
}
}
