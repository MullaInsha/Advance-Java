package Second;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CloseWithFinally {
public static void main(String[] args) {
	Connection con=null;
	try {
		Class.forName("org.postgresql.Driver");
		con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/company?user=postgres&password=root");
		System.out.println("connection created");
		Statement s=con.createStatement();
		String sql="INSERT INTO employee VALUES(105,'zoha','923717','zoha@gmail.com')";
		s.executeUpdate(sql);
		System.out.println("executed");
		
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	finally {
		try {
			if(con!=null) {
			con.close();
			System.out.println("closed");}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
}
