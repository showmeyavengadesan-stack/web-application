package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if(session==null){

            response.sendRedirect("login.html");
            return;
        }

        User user=(User)session.getAttribute("user");

        out.println("<h2>Welcome "+user.getUsername()+"</h2>");

        out.println("<h3>Login Successful</h3>");

        out.println("<br>");

        out.println("<a href='LogoutServlet'>Logout</a>");

    }

}