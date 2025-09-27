package Student;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
public static void main(String[] args) {
	ConfigurableApplicationContext c=new ClassPathXmlApplicationContext("Student.xml");
	Student s=(Student) c.getBean("myStudent");
	s.disp();
	Student s1=(Student) c.getBean("myStudent1");
	s1.disp();
	
}
}
