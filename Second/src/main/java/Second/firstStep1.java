package Second;

public class firstStep1 {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		
		System.out.println("first step completed");
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block		
		e.printStackTrace();
	}
}
}
