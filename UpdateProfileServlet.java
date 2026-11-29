package userApp;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/update")

public class UpdateProfileServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

	    HttpSession session = req.getSession(false);

	    if (session == null || session.getAttribute("ubean") == null) {
	        req.setAttribute("msg", "Session expired...<br>");
	        req.getRequestDispatcher("Msg.jsp").forward(req, res);
	        return;
	    }

	    UserBean ub = (UserBean) session.getAttribute("ubean");

	    ub.setAddr(req.getParameter("addr"));
	    ub.setMid(req.getParameter("mid"));
	    ub.setPhno(Long.parseLong(req.getParameter("phno")));

	    int k = new UpdateProfileDAO().update(ub);

	    if (k > 0) {
	        req.setAttribute("fname", ub.getFname());
	        req.setAttribute("msg", "Profile Updated Successfully...<br>");
	        req.getRequestDispatcher("updateProfile.jsp").forward(req, res);
	    }
		}
		
	}


