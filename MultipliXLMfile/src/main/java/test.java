import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {
	public static void main(String[] args) {
		ConfigurableApplicationContext cac1=new ClassPathXmlApplicationContext("config1.xml");
		Student s=(Student) cac1.getBean("myStudent");
		//System.out.println(s.name);
		System.out.println(s.grade);
		//System.out.println(s.getName());
		System.out.println(s.getEmail());
		s.study();
		
	}
}
