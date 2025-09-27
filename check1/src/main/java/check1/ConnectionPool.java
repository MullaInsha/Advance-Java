package check1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.postgresql.Driver;

public class ConnectionPool {

	
	static Connection con = null;
	
	public static Connection getConnection()

	{
		String url = "jdbc:postgresql://localhost:5432/rdb";
		String user = "postgres";
		String password = "root";
		
		Driver driver = new Driver();
		
		
		System.out.println("Driver is loaded");
		
		try {
			DriverManager.registerDriver(driver);
			con = DriverManager.getConnection(url, user, password);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		System.out.println("Connection is created");

		return con;

	}

}
