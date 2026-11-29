package userApp;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/logout")
public class LogOutServlet extends HttpServlet {
	protected void doGet(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

	    HttpSession session = req.getSession(false);

	    if (session != null) {
	        session.invalidate();
	        req.setAttribute("msg", "User Logout Successfully...<br>");
	    } else {
	        req.setAttribute("msg", "Session Expired...<br>");
	    }

	    req.getRequestDispatcher("Msg.jsp").forward(req, res);
	}

}
