package MapObject;

import MapObject.Book;
import java.util.Map;

public class Student {
String name;
Map<Integer,Book> map;
public Student(String name, Map<Integer, Book> map) {
	super();
	this.name = name;
	this.map = map;
}
public void display() {
	System.out.println(name);
	for (Map.Entry<Integer, Book> m : map.entrySet()) {
		System.out.println(m.getKey());
		//System.out.println(m.getValue());
		Book value = m.getValue();
		
		
		System.out.println(value.name);
		System.out.println(value.days);
	}
	
}
}
