package com.ty;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

	
	//variable injection
//	@Value(value="Insha")
	String name;
//	@Value(value="Insha@gmail.com")
String email;




//
//public String getName() {
//	return name;
//}

//setter injection
//@Value(value="Insha")
//public void setName(String name) {
//	this.name = name;
//}
//public String getEmail() {
//	return email;
//}


//setter injection
//@Value(value="Insha@gmail")
//public void setEmail(String email) {
//	this.email = email;
//}
public void name() {
	System.out.println("Student name");
	System.out.println(name);
	System.out.println(email);
}




public Student(@Value(value="Insha")String name, @Value(value="Insha@gmail")String email) {
	super();
	this.name = name;
	this.email = email;
}
}
