package Second;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Step2_method1 {
public static void main(String[] args) {
	String url="jdbc:postgresql://localhost:5432/company";
	String user="postgres";
	String pass="root";
	try {
		Class.forName("org.postgresql.Driver");
		System.out.println("loaded");
		
		Connection con=DriverManager.getConnection(url,user,pass);
		System.out.println("connected");
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
