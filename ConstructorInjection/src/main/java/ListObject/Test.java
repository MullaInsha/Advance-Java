package ListObject;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
public static void main(String[] args) {
	ConfigurableApplicationContext c=new ClassPathXmlApplicationContext("ListObject.xml");
	Student s=(Student) c.getBean("myStudent");
	s.disp();
}
}
