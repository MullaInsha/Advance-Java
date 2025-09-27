import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Test {
	public static void main(String[] args) {
		Connection connection=ConnectionPool.giveConnection();
		try {
		Statement stm=connection.createStatement();
		String sql="insert into employee values(2000,'deeba',966554,'deeba@gmail.com')";
		int update=stm.executeUpdate(sql);
		System.out.println("added");
		ConnectionPool.submitConnection(connection);
		System.out.println("Saved");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}



}
