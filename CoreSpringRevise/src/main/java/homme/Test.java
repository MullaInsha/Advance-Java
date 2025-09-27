package homme;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class Test {
public static void main(String[] args) {
//	Resource r=new ClassPathResource("student.xml");
//	BeanFactory b=new XmlBeanFactory(r);
//	Student s=(Student) b.getBean("myStudent");
//	System.out.println(s);
	
	ConfigurableApplicationContext c=new AnnotationConfigApplicationContext(Config.class);
	Student s=(Student) c.getBean("go");
	Student s1=(Student) c.getBean("go");
	Student s2=(Student) c.getBean("go");
//	s.test();
//	s.end();

	
	System.out.println(s);
	System.out.println(s1);
	System.out.println(s2);
	
//	ConfigurableApplicationContext c=new ClassPathXmlApplicationContext("student.xml");
//	Employee s=(Employee) c.getBean("myEmployee");
//	s.test();
//	System.out.println(s);
}
}
