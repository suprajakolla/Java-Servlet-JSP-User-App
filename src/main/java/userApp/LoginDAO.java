
package userApp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.mindrot.jbcrypt.BCrypt;

public class LoginDAO {
    public UserBean ub = null;

    public UserBean login(String name, String word) {
        try {
            Connection con = DBConnection.getCon();

            PreparedStatement ps = con.prepareStatement(
                "select * from userreg60 where username=?"
            );

            ps.setString(1, name);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String hashedPassword = rs.getString("password");

                if (BCrypt.checkpw(word, hashedPassword)) {
                    ub = new UserBean();

                    ub.setUname(rs.getString("username"));
                    ub.setPword(hashedPassword);
                    ub.setFname(rs.getString("fname"));
                    ub.setLname(rs.getString("lname"));
                    ub.setAddr(rs.getString("addr"));
                    ub.setMid(rs.getString("mid"));
                    ub.setPhno(rs.getLong("phno"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ub;
    }
}
