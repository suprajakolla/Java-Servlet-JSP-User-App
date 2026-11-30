
package userApp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import org.mindrot.jbcrypt.BCrypt;

public class RegisterDAO {
    public int k = 0;

    public int insert(UserBean ub) {
        try {
            Connection con = DBConnection.getCon();

            String hashedPassword =
                BCrypt.hashpw(ub.getPword(), BCrypt.gensalt());

            PreparedStatement ps = con.prepareStatement(
                "insert into userreg60 values(?,?,?,?,?,?,?)"
            );

            ps.setString(1, ub.getUname());
            ps.setString(2, hashedPassword);
            ps.setString(3, ub.getFname());
            ps.setString(4, ub.getLname());
            ps.setString(5, ub.getAddr());
            ps.setString(6, ub.getMid());
            ps.setLong(7, ub.getPhno());

            k = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return k;
    }
}
