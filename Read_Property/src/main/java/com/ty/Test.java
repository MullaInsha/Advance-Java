package com.ty;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
public static void main(String[] args) {
	ConfigurableApplicationContext c=new AnnotationConfigApplicationContext(Config.class);
	Student s=(Student)c.getBean("student");
	s.disp();
}
}
