import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {
	private static String url="jdbc:postgresql://localhost:5432/company";
	private static String username="postgres";
	private static String password="root";
	private static String driver="org.postgresql.Driver";;
	private static List<Connection> connectionPool=new ArrayList<Connection>();
	private static final int POOL_SIZE=5;
	static {
		try {
			Class.forName(driver);
			for (int i = 0; i < POOL_SIZE; i++) {
				Connection connection=createConnection();
				connectionPool.add(connection);
			}
		
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
   public static Connection createConnection(){
		Connection connection=null;
		try {
			connection=DriverManager.getConnection(url,username,password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return connection;
	}
   public static Connection giveConnection() {
	   if(!connectionPool.isEmpty()) {
		   return connectionPool.remove(0);
	   }
	   else {
		   Connection connection=createConnection();
		   return connection;
	   }
   }
   public static void submitConnection(Connection connection) {
	   if(connectionPool.size()<POOL_SIZE) {
		   connectionPool.add(connection);
	   }
	   else {
		   try {
			connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   }
   }
}
