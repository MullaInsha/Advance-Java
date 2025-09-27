package Second;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Step2_method2 {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		System.out.println("loaded");
		
		Connection c=DriverManager.getConnection("jdbc:postgresql://localhost:5432/company?user=postgres&password=root");
	System.out.println("connection created");
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
