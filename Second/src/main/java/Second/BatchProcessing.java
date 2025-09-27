package Second;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class BatchProcessing {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/company?user=postgres&password=root");
		Statement s=con.createStatement();
		String sql="insert into employee values(61,'jaza',88678,'jaza@gmail.com')";
		String sql1="insert into employee values(62,'zehra',65875478,'zehra@gmail.com')";
		String sql2="insert into employee values(5490,'ayesha',654678,'ayesha@gmail.com')";
		String sql3="insert into employee values(5200,'ayesha',654678,'ayesha@gmail.com')";
		String sql4="update employee set email='ayesha123@gmail.com' where name='ayesha'";
	     s.addBatch(sql1);
	     s.addBatch(sql2);
	     s.addBatch(sql3);
	     s.addBatch(sql4);
	     
	     int[] result=s.executeBatch();
	     for (int i = 0; i < result.length; i++) {
			System.out.println(result[i]);
		}
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
}
}
