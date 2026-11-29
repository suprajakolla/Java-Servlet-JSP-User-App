package userApp;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/view")
public class ViewProfileServlet extends HttpServlet {
	protected void doGet(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

	    HttpSession session = req.getSession(false);

	    if (session == null || session.getAttribute("ubean") == null) {
	        req.setAttribute("msg", "Session expired...<br>");
	        req.setAttribute("type", "view");
	        req.getRequestDispatcher("Msg.jsp").forward(req, res);
	    } else {
	        UserBean ub = (UserBean) session.getAttribute("ubean");

	        String fname = ub.getFname();
	        req.setAttribute("fname", fname);

	        req.getRequestDispatcher("viewProfile.jsp").forward(req, res);
	    }
	}

}
