
package userApp;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection con = null;

    public DBConnection() {}

    static {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            String dburl = System.getenv("DB_URL");
            String uname = System.getenv("DB_USERNAME");
            String pword = System.getenv("DB_PASSWORD");

            con = DriverManager.getConnection(dburl, uname, pword);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getCon() {
        return con;
    }
}
