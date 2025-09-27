package Second;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TryWithResourcce {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	try(Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/company?user=postgres&password=root"))
	{
		System.out.println("connection created");
		Statement s=con.createStatement();
		String sql="INSERT INTO employee VALUES(1069,'zoha','923717','zoha@gmail.com')";
		s.executeUpdate(sql);
		System.out.println("executed");
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
