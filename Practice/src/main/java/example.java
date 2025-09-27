import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class example {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		Connection con=pool.giveConnection();
		Statement s=con.createStatement();
		String sql="insert into places values(103,'madiha')";
		s.execute(sql);
		pool.submitConnection(con);
		
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
