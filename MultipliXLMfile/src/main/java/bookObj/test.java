package bookObj;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import  bookObj.Student;

public class test {
public static void main(String[] args) {
	ConfigurableApplicationContext cac1=new ClassPathXmlApplicationContext("bookObj.xml");
	Student s=(Student) cac1.getBean("myStudent");
	s.detail();
}
}
