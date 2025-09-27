
public class Student {
private String name;
String address;
long phone;

public Student(String name, String address, long phone) {
	
	this.name = name;
	this.address = address;
	this.phone = phone;
}

public void display() {
	System.out.println(name);
	System.out.println(address);
	System.out.println(phone);
}

}
