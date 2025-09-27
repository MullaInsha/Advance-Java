package ListObject;

import java.util.List;

public class Student {
String name;
List<Subject> sub;
public Student(String name, List<Subject> sub) {
	super();
	this.name = name;
	this.sub = sub;
}
public void disp() {
	System.out.println(name);
	for (Subject subject : sub) {
		System.out.println(subject.name);
		System.out.println(subject.days);
	}
}
}
