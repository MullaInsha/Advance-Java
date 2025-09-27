import java.util.Scanner;

public class Student {
	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		String name=s.next();
		System.out.println(name);
	}

	String grade="A";
	//private String name;
	private String email;
//	
//	public String toString() {
//		return name+" "+email;
//	}
//public String getName() {
//		return name;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
public void study() {
	System.out.println("studing");
}
}
