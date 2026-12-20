
package in.kce.wad.servlet;

import java.io.*;
import java.util.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;


import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        String username =
            (String) session.getAttribute("username");

        UserDAO dao = new UserDAO();

        List<User> users = dao.getAllUsers();

        out.println("<html><body>");

        out.println("<h2>Welcome, " + username + "!</h2>");

        out.println("<h3>Login successful</h3>");

        out.println("<h3>Registered Blood Donors</h3>");

        out.println("<table border='1' cellpadding='8'>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Donor Name</th>");
        out.println("<th>Username</th>");
        out.println("<th>Email</th>");
        out.println("<th>Blood Group</th>");
        out.println("<th>Phone</th>");
        out.println("</tr>");

        for (User u : users) {

            out.println("<tr>");

            out.println("<td>" + u.getId() + "</td>");
            out.println("<td>" + u.getDonorName() + "</td>");
            out.println("<td>" + u.getUsername() + "</td>");
            out.println("<td>" + u.getEmail() + "</td>");
            out.println("<td>" + u.getBloodGroup() + "</td>");
            out.println("<td>" + u.getPhone() + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><a href='LogoutServlet'>Logout</a>");

        out.println("<hr>Register No: YOUR_REGISTER_NUMBER");
        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}
