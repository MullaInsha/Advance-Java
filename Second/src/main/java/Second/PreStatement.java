package Second;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PreStatement {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/company?user=postgres&password=root");
		
		
		String sql="insert into employee values(?,?,?,?)";
		PreparedStatement p=con.prepareStatement(sql);
		p.setInt(1, 107);
		p.setString(2,"samiha");
		p.setLong(3, 986795845);
		p.setString(4, "samiha@gmail.com");
		p.execute();
		System.out.println("inserted");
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
