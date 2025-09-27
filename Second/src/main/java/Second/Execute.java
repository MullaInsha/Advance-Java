package Second;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Execute {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/company?user=postgres&password=root");
		Statement s=con.createStatement();
		String sql="insert into employee values(51,'ayesha',654678,'ayesha@gmail.com')";
		String sql1="select * from employee";
		System.out.println(s.execute(sql));//false
		System.out.println(s.execute(sql1));//true
		con.close();
		
				
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
}
}
