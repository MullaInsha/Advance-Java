package Student;

public class Student {
	public Student() {
		
	}
public Student(String name, String email) {
		super();
		this.name = name;
		this.email = email;
	}

private String name;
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
