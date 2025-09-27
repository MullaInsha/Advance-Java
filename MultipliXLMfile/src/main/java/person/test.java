package person;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {
	public static void main(String[] args) {
		ConfigurableApplicationContext cac1=new ClassPathXmlApplicationContext("person.xml");
		Person person=(Person) cac1.getBean("myPerson");
		person.details();
	}
	
}
