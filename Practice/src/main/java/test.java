import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

import org.postgresql.Driver;

public class test {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		System.out.println("done");
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	try(Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/mumbai?user=postgres&password=root")){
	
		CallableStatement c=con.prepareCall("select mfunction(?)");
	
		c.setString(1,"samiha");
		c.execute();
		
		
		ResultSet r=c.getResultSet();
		if(r.next()) {
		System.out.println(r.getInt(1));
		}
//		DatabaseMetaData m=con.getMetaData();
//		System.out.println(m.getDriverName());
//		System.out.println(m.getDriverVersion());
//		System.out.println(m.getUserName());
//		System.out.println(m.supportsStoredProcedures());
//		System.out.println(m.supportsFullOuterJoins());
//		
//		Statement stm=con.createStatement();
//		String sql="select * from places";
//		stm.execute(sql);
//		ResultSet r=stm.getResultSet();
//		
//		ResultSetMetaData rs=r.getMetaData();
//		System.out.println(rs.getColumnCount());
//		System.out.println(rs.getColumnName(2));
		
		
//		String sql="insert into places values(7,'office')";
//		String sql1="update places set name='GateOfIndia'  where id=1";
//		String sql2="delete from places where id=6";
//		
//		Statement stm=con.createStatement();
//		stm.addBatch(sql);
//		stm.addBatch(sql1);
//		stm.addBatch(sql2);
//		
//		int[] x=stm.executeBatch();
//		for (int i = 0; i < x.length; i++) {
//			System.out.println(x[i]);
//		}
		
		 
		
		
//		String sql="insert into places values(?,?)";
//		
//		String sql="select * from places";
//		PreparedStatement ps=con.prepareStatement(sql);
////		ps.setInt(1,6);
////		ps.setString(2, "Chaupati");
//		ps.execute();
//		
//		ResultSet r=ps.getResultSet();
//		System.out.println(r);
//		while(r.next()){
//			int a=r.getInt(1);
//			String b=r.getString(2);
//			System.out.println(a);
//			System.out.println(b);
//		}
		
	}
//	String url="jdbc:postgresql://localhost:5432/mumbai";
//	String user_name="postgres";
//	String pass="root";
//	Connection con=null;
//	Driver d=new Driver();
//	try {
//		DriverManager.registerDriver(d);
//		System.out.println("go");
//		
//		FileInputStream file=new FileInputStream("config.properties");
//		Properties p=new Properties();
//		p.load(file);
//		String url=p.getProperty("url");
//		String username=p.getProperty("username");
//		String password=p.getProperty("password");
//		
//		con=DriverManager.getConnection(url,username,password);
//		System.out.println("connected");
//	
//		
//		
//		
//	} catch (SQLException e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	} catch (FileNotFoundException e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	} catch (IOException e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}
//	finally {
//		try {
//			if(con!=null) {
//			con.close();
//			System.out.println("closed");}
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	}
 catch (SQLException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
}
}
