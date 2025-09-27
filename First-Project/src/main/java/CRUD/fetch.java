package CRUD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class fetch {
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
			
			
			
			String sql="select * from employee";
			//step 4
			ResultSet rs=stm.executeQuery(sql);
			while(rs.next()) {
				int eid=rs.getInt(1);
				String name=rs.getString(2);
				int mobile=rs.getInt(3);
				String email=rs.getString(4);
				System.out.println(eid);
				System.out.println(name);
				System.out.println(mobile);
				System.out.println(email);
			}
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