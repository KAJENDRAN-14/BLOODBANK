
package in.kce.wad.servlet;

import java.io.*;
import java.util.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import in.kce.wad.dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            out.println("<html><body>");

            out.println("<h2>Invalid username or password</h2>");

            out.println("<a href='login.html'>Try Again</a>");

            out.println("<hr>Register No: YOUR_REGISTER_NUMBER");
            out.println("<br>Server Time: " + new Date());

            out.println("</body></html>");
        }
    }
}
