import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver1 {
public static void main(String[] args) {
	ConfigurableApplicationContext cac=new ClassPathXmlApplicationContext("Config2.xml");
	Employee e=(Employee) cac.getBean("myEmployee");
	e.work();
	
	ConfigurableApplicationContext cac1=new ClassPathXmlApplicationContext("config1.xml");
	Student s=(Student) cac1.getBean("myStudent");
	s.study();
}
}
