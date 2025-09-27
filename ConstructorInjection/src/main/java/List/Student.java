package List;

import java.util.List;

public class Student {
String name;
List<String> subject;
public Student(String name, List<String> subject) {
	super();
	this.name = name;
	this.subject = subject;
}
public void disp() {
	System.out.println(name);
	for (String string : subject) {
		System.out.println(string);
	}
	
}

}
