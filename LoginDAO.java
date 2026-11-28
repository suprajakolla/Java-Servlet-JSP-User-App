package userApp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class LoginDAO {
	public UserBean ub=null;
	public UserBean login(String name, String word){
		try {
			Connection con=DBConnection.getCon();
			PreparedStatement ps=con.prepareStatement("select * from userreg60 where username=? and password=?");
			ps.setString(1,name);
			ps.setString(2, word);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				 ub=new UserBean();
				ub.setUname(rs.getString(1));
				ub.setPword(rs.getString(2));
				ub.setFname(rs.getString(3));
				ub.setLname(rs.getString(4));
				ub.setAddr(rs.getString(5));
				ub.setMid(rs.getString(6));
				ub.setPhno(rs.getLong(7));
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return ub;
	}
	

}
