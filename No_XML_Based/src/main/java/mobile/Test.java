package mobile;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//import mobile.ApplicationConfiguration;


public class Test {
public static void main(String[] args) {
	ConfigurableApplicationContext a=new AnnotationConfigApplicationContext(ApplicationConfiguration.class);
	Base p=(Base) a.getBean("base");
	p.use();
}
}
