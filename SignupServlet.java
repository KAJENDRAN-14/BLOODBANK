
package in.kce.wad.servlet;

import java.io.*;
import java.util.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import in.kce.wad.model.User;
import in.kce.wad.dao.UserDAO;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        User u = new User();

        u.setDonorName(request.getParameter("donorName"));
        u.setUsername(request.getParameter("username"));
        u.setPassword(request.getParameter("password"));
        u.setEmail(request.getParameter("email"));
        u.setBloodGroup(request.getParameter("bloodGroup"));
        u.setPhone(request.getParameter("phone"));

        UserDAO dao = new UserDAO();

        out.println("<html><body>");

        if (dao.register(u)) {
            out.println("<h2>Sign-up successful!</h2>");
            out.println("<a href='login.html'>Login Now</a>");
        } else {
            out.println("<h2>Username already exists "
                      + "or registration failed</h2>");
            out.println("<a href='signup.html'>Try Again</a>");
        }

        out.println("<hr>Register No: YOUR_REGISTER_NUMBER");
        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}
