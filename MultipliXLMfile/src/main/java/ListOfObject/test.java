package ListOfObject;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import person.Person;

public class test {
public static void main(String[] args) {
	ConfigurableApplicationContext cac1=new ClassPathXmlApplicationContext("listobject.xml");
	Student s=(Student) cac1.getBean("myStudent");
	s.details();
	
	//for particular subject
	Subject sub=(Subject) cac1.getBean("mySub1");
	sub.see();
}
}
