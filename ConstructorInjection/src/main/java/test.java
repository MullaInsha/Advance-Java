import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {
public static void main(String[] args) {
	ConfigurableApplicationContext c=new ClassPathXmlApplicationContext("Student.xml");
	Student s=(Student) c.getBean("myStudent");
	s.display();
	
}
}
