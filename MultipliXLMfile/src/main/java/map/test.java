package map;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {
	public static void main(String[] args) {
		ConfigurableApplicationContext cac1=new ClassPathXmlApplicationContext("map.xml");
		Student s=(Student) cac1.getBean("myStudent");
		s.detail();
	}
	
}
