package userApp;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/logout")
public class LogOutServlet extends HttpServlet {
	protected void doGet(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException{
		Cookie c[]=req.getCookies();
		if(c==null) {
			req.setAttribute("msg","Session Expired........<br>");
		}
		else {
			c[0].setMaxAge(0);
			res.addCookie(c[0]);
			req.setAttribute("msg","User Logout Successfully...<br>");
		}
		req.getRequestDispatcher("Msg.jsp").forward(req, res);

	}

}
