package com.ty;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver2 {
public static void main(String[] args) {
	ConfigurableApplicationContext c=new ClassPathXmlApplicationContext("config.xml");
	//MyClass m=(MyClass) c.getBean("go");
	MyClass m=(MyClass) c.getBean("myClass");
	m.clas();
}
}
