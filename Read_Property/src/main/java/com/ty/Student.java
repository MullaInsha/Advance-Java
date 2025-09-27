package com.ty;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class Student {
	
@Value(value="${uName}")
private String name;


@Value(value="${userEmail}")
private String email;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public void disp() {
	System.out.println(name);
	System.out.println(email);
}
}
