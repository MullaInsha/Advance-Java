package List;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
public static void main(String[] args) {
	ConfigurableApplicationContext c=new ClassPathXmlApplicationContext("List.xml");
	Student s=(Student) c.getBean("myStudent");
	s.disp();
}
}
