package revision;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class r {
	Connection connection=revision.giveConnection();
	try {
	Statement stm=connection.createStatement();
	String sql="insert into employee values(2000,'deeba',966554,'deeba@gmail.com')";
	int update=stm.executeUpdate(sql);
	System.out.println("added");
	revision.submitConnection(connection);
	System.out.println("Saved");
	}
	catch(SQLException e) {
		e.printStackTrace();
	}
}
