package com.ty.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Person {
@Autowired
Mobile mobile;
public void disp() {
	System.out.println("person is using mobile");
	mobile.ring();
}
}
