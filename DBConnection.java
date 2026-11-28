package userApp;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection con=null;
	public DBConnection() {}
	static {
	try {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		con=DriverManager.getConnection(DBInfo.dburl,DBInfo.uname,DBInfo.pword);
		
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	}
	public static Connection getCon() {
		return con;
	}

}
