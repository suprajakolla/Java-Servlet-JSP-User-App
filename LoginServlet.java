package userApp;

import java.io.IOException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/log")
public class LoginServlet extends HttpServlet {
	public void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
		String name=req.getParameter("uname");
		String pword=req.getParameter("pword");
		UserBean ub=new LoginDAO().login(name, pword);
		if(ub==null) {
			req.setAttribute("msg","Invalid Username or Password...");
			req.getRequestDispatcher("Msg.jsp").forward(req, res);
			req.setAttribute("type", "login");
		}
		else {
			ServletContext sc=req.getServletContext();
			sc.setAttribute("ubean",ub);
			Cookie ck=new Cookie("fname",ub.getFname());
			res.addCookie(ck);;
			req.getRequestDispatcher("login.jsp").forward(req, res);
			}
		
		
	}

}
