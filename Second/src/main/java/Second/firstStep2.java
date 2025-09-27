package Second;


import java.sql.DriverManager;
import java.sql.SQLException;

import org.postgresql.Driver;

public class firstStep2 {
public static void main(String[] args) {
Driver d=new Driver();
	try {
		DriverManager.registerDriver(d);
		System.out.println("Step Completed");
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
