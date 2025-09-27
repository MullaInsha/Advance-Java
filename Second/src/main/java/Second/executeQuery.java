package Second;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class executeQuery {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/company?user=postgres&password=root");
		Statement s=con.createStatement();
		String sql="insert into employee values(52,'ayesha',654678,'ayesha@gmail.com')";
		String sql1="select * from employee";
		System.out.println(s.executeQuery(sql1));//execute successfully
		System.out.println(s.executeQuery(sql));//exception
		
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
