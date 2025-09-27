package Second;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Step2_method3 {
public static void main(String[] args) {
	try {
		FileInputStream file=new FileInputStream("db_config.properties");		
		Properties p=new Properties();
		p.load(file);		
		String driver=p.getProperty("driver");
		Class.forName(driver);
		System.out.println("loaded");
		
		
		String url=p.getProperty("url");
		String user=p.getProperty("username");
		String password=p.getProperty("password");
		
		Connection con=DriverManager.getConnection(url,user,password);
		System.out.println(con);
		System.out.println("connected");
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
