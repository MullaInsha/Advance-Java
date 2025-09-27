package Map;

import java.util.Map;

public class Student {
String name;
Map<String,Double> book;
public Student(String name, Map<String, Double> book) {
	super();
	this.name = name;
	this.book = book;
}
public void disp() {
	System.out.println(name);
	for (Map.Entry<String,Double> e :book.entrySet()) {
		System.out.println(e.getKey());
		System.out.println(e.getValue());
		
	}
	System.out.println();
}

}
