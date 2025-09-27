package com.ty.bean;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
	
public class Test {
public static void main(String[] args) {
	ConfigurableApplicationContext c= new AnnotationConfigApplicationContext(Config.class);
	Mobile m=(Mobile) c.getBean("mobile");
//	Person p=(Person) c.getBean("person");
//	p.disp();
	System.out.println(m);
	
	Mobile m1=(Mobile) c.getBean("mobile");
	System.out.println(m1);
}
}
 