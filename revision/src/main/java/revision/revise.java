package revision;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class revise {
	private static String url="jdbc:postgresql://localhost:5432/insha";
	private static String user="postgres";
	private static String pass="root";
	private static String driver="org.postgresql.Driver";
	
	private static List<Connection> l=new ArrayList<Connection>();
	private static int pool_sixe=5;
	
	static {
		try {
			Class.forName(driver);
			for (int i = 0; i <  pool_sixe; i++) {
				Connection c=createConnection();
				l.add(c);
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static Connection createConnection() {
		Connection c=null;
		
		try {
			c=DriverManager.getConnection(url,user,pass);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return c;
	}
	public static Connection giveconnection() {
		if(!l.isEmpty()) {
			return l.remove(0);
		}
		else {
			Connection c=createConnection();
			return c;
		}
	}
	
	public static void submit(Connection con) {
		if(l.size()<pool_sixe) {
			l.add(con);
		}
		else {
			try {
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	public static void main(String[] args) {
		Connection connection=revise.giveconnection();
		try {
		Statement stm=connection.createStatement();
		String sql="insert into class values(100,'sa')";
		int update=stm.executeUpdate(sql);
		System.out.println("added");
		revise.submit(connection);
		System.out.println("Saved");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		
		
//		Driver d=new Driver();
//		try(Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/insha?user=postgres&password=root")){
//			DriverManager.registerDriver(d);
//			System.out.println("loaded");
//			FileInputStream file=new FileInputStream("property.properties");
//			Properties p=new Properties();
//			p.load(file);
//			String url=p.getProperty("url");
//			String user=p.getProperty("user");
//			String pass=p.getProperty("pass");
//			
//			
//			System.out.println("connected");
//			
//			
//			Statement stm=con.createStatement();
//			String sql="insert into class values(1,'insha')";
//			stm.execute(sql);
			//ResultSet rr=stm.getResultSet();
//			String sql="insert into class values(1,'insha')";
//			stm.execute(sql);
//			System.out.println("added");
//			String sql="select * from class";
//			String sql1="insert into class values(9,'insha')";
//			String sql2="delete from class where id=5";
//			String sql3="update class set name='sam' where id=6";

			
//			PreparedStatement stm=con.prepareStatement(sql);
//			Statement stm=con.createStatement();
//			stm.execute(sql);
//			
//			
//		
//			stm.addBatch(sql);
//			stm.addBatch(sql1);
//			stm.addBatch(sql2);
//			stm.addBatch(sql3);
//			
//			int[] a=stm.executeBatch();
//			System.out.println(a);
//		    for (int i = 0; i < a.length; i++) {
//				System.out.println(a[i]);
//			}
//			while(i.next()) {
//				System.out.println(i.getInt(1));
//				System.out.println(i.getString(2));
//				
//			}
//			String s="call classprocedure(?,?)";
//			String s="select classfunction(?)";
//			CallableStatement c=con.prepareCall(s);
//			c.setInt(1, 10);
//			//c.setString(2, "madi");
//			c.execute();
//			System.out.println("added");
//			
//			
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (FileNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
	}
}
