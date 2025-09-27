import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class StoredProcedure {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
	} catch (ClassNotFoundException e) {
		e.printStackTrace();
	}
	try(Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/school?user=postgres&password=root");){
		CallableStatement cstm=con.prepareCall("call student_procedure(?,?,?,?,?)");
		cstm.setInt(1, 2);
		cstm.setString(2,"samiha");
		cstm.setLong(3,87654l);
		cstm.setString(4,"Bhiwandi");
		cstm.setString(5,"A+");
		
		cstm.execute();
		System.out.println("inserted");
		
	}
	catch(SQLException e){
		e.printStackTrace();
		
	}
	

}
}
