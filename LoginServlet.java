package userApp;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/log")
public class LoginServlet extends HttpServlet {
	public void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException, ServletException{
		String name=req.getParameter("uname");
		String pword=req.getParameter("pword");
		UserBean ub=new LoginDAO().login(name, pword);
		if(ub==null) {
			req.setAttribute("msg", "Invalid Username or Password...");
			req.setAttribute("type", "login");
			req.getRequestDispatcher("Msg.jsp").forward(req, res);
		}
		else {
			HttpSession session = req.getSession();
			session.setAttribute("ubean", ub);
			Cookie ck=new Cookie("fname",ub.getFname());
			res.addCookie(ck);
			req.getRequestDispatcher("login.jsp").forward(req, res);
			}
		
		
	}

}
