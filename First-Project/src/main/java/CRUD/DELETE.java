package CRUD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DELETE {
	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5432/company";
		String user="postgres";
		String pass="root";
		try {
			
			//step1
			Class.forName("org.postgresql.Driver");
			System.out.println("driver loaded");
			
			//step2
			Connection con=DriverManager.getConnection(url,user,pass);
			System.out.println("connection is done");
			
			//step 3
			Statement stm=con.createStatement();
			System.out.println("statement created");
			
			
			
			String sql="DELETE FROM employee WHERE name='insha" ;
			//step 4
			stm.execute(sql);
			System.out.println("executed");
			
			//step 5
			con.close();
			System.out.println("connection is  closed");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
}
}