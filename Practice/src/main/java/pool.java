import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class pool {
	private static String url="jdbc:postgresql://localhost:5432/mumbai";
	private static String user_name="postgres";
	private static String pass="root";
	private static List<Connection> l=new ArrayList<Connection>();
	private static final int size=5;
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			for (int i = 0; i < size; i++) {
				Connection con=createConnection();
				l.add(con);
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static Connection createConnection() {
		Connection con=null;
		try {
			con = DriverManager.getConnection(url,user_name,pass);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return con;
	}
	public static Connection giveConnection() {
		if(!l.isEmpty()) {
			return l.remove(0);
			
		}
		else {
			Connection con=createConnection();
			return con;
		}
	
	}
	public static void submitConnection(Connection connection) {
		if(l.size()<size) {
			l.add(connection);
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
