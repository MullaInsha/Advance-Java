package ListOfObject;

import java.util.List;

public class Student {
private String name;
private String email;
private List<Subject> subject;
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
public List<Subject> getSubject() {
	return subject;
}
public void setSubject(List<Subject> subject) {
	this.subject = subject;
}
public void details() {
	System.out.println(name);
	System.out.println(email);
	for (Subject sub : subject) {
		sub.see();
	}
}
}
