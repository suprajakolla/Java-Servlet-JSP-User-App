package userApp;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateProfileDAO {
	public int k=0;
	public int update(UserBean ub) {
		try {
			Connection con=DBConnection.getCon();
			PreparedStatement ps=con.prepareStatement("update userreg60 set addr=?,mid=?,phno=? where username=? and password=?");
			ps.setString(1,ub.getAddr());
			ps.setString(2, ub.getMid());
			ps.setLong(3,ub.getPhno());
			ps.setString(4,ub.getUname());
			ps.setString(5, ub.getPword());
			 k=ps.executeUpdate();
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return k;
		
	}

}
