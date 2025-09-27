import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
public class Function {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
	} catch (ClassNotFoundException e) {
		e.printStackTrace();
	}
	try(Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/company?user=postgres&password=root");){
		CallableStatement cstm=con.prepareCall("select employee_count_by_name(?)");
		cstm.setString(1,"ayesha");
		ResultSet resultset=cstm.executeQuery();
		
		if(resultset.next()) {
			System.out.println(resultset.getInt(1));
			
		}
		else {
			System.out.println("not");
		}
		
		
	}
	catch(SQLException e){
		e.printStackTrace();
		
	}
	

}
}
