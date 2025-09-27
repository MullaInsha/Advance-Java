import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MetaData {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");		
		Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/company?user=postgres&password=root");
		DatabaseMetaData db=con.getMetaData();
		System.out.println(db.getDriverName());
		System.out.println(db.getDriverVersion());
		System.out.println(db.getUserName());
		System.out.println(db.supportsStoredProcedures());
		System.out.println(db.supportsFullOuterJoins());
	} catch (ClassNotFoundException e) {
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
