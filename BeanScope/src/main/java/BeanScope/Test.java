package BeanScope;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Test {
public static void main(String[] args) {
	ConfigurableApplicationContext c= new AnnotationConfigApplicationContext(Config.class);
	Student s=(Student)c.getBean("student");
	System.out.println(s);	
	
	Student s1=(Student)c.getBean("student");
	System.out.println(s1);
	
	Student s2=(Student)c.getBean("student");
	System.out.println(s2);
}
}
