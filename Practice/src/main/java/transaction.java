import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class transaction {
public static void main(String[] args) {
	Connection con=pool.giveConnection();
try {
	
	con.setAutoCommit(false);
	Statement s=con.createStatement();
	String sql1="insert into places values(110,'madiha')";
	s.execute(sql1);
	String sql2="insert into places values(111,'madiha')";
	s.execute(sql2);
	
	if(go.isSuccess()) {
		String sql3="insert into places values(109,'madiha')";
		s.execute(sql3);
		
		con.commit();
	}
	else {
		con.rollback();
		System.out.println("failed");
	}
	pool.submitConnection(con);
	System.out.println("closed");
}  catch (SQLException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}

}
}
