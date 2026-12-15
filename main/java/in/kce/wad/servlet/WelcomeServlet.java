
package in.kce.wad.servlet;

import java.io.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import in.kce.wad.model.User;
import in.kce.wad.dao.UserDAO;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Check login session
        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username =
            (String) session.getAttribute("username");

        // Get registered donors
        UserDAO dao = new UserDAO();
        List<User> users = dao.getAllUsers();

        out.println("<html>");
        out.println("<head><title>Blood Bank</title></head>");
        out.println("<body>");

        out.println("<h2>Domine Blood Bank</h2>");

        out.println("<h3>Welcome, " + username + "!</h3>");

        out.println("<h3>Registered Donors List</h3>");

        out.println("<table border='1' cellpadding='10'>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Username</th>");
        out.println("<th>Email</th>");
        out.println("</tr>");

        for (User u : users) {

            out.println("<tr>");

            out.println("<td>" + u.getId() + "</td>");

            out.println("<td>" + u.getUsername() + "</td>");

            out.println("<td>" + u.getEmail() + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br>");

        out.println("<a href='LoginServlet'>Logout</a>");

        out.println("</body>");
        out.println("</html>");
    }
}
