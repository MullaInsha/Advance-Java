import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;

public class SavedRecord {
public static void main(String[] args) {
	Connection connection=ConnectionPool.giveConnection();
	
	
	try {
		
		connection.setAutoCommit(false);
		Statement stm=connection.createStatement();
		String sql="insert into booking values(103,'Bhiwandi','padgha')";
		stm.execute(sql);
		
		Savepoint savePoint=connection.setSavepoint();
		
		Statement stm1=connection.createStatement();
		String sql1="insert into passenger values(105,'insha',6767698,22)";
		stm.execute(sql1);
		
		Statement stm2=connection.createStatement();
		String sql2="insert into passenger values(104,'samiha',23676768,23)";
		stm.execute(sql2);
		
		
		
		if(DemoPaymentGateWay.isSuccess()) {
			Statement stm3=connection.createStatement();
			String sql3="insert into payment values(103,20000,1000)";
			stm.execute(sql3);
			
			connection.commit();
			System.out.println("payment is successful");
		}
		else {
			connection.rollback(savePoint);
			connection.commit();
			System.out.println("payment is saved partially");
			
		}
		ConnectionPool.submitConnection(connection);		
		System.out.println("closed");
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
