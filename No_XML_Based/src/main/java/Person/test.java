package Person;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class test {
public static void main(String[] args) {
	ConfigurableApplicationContext a=new AnnotationConfigApplicationContext(ApplicationConfiguration.class);
	Person p=(Person) a.getBean("person");
	p.walk();
}
}
