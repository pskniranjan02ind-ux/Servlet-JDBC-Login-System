
package in.kce.wad.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import in.kce.wad.dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
    
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();

            out.println("<html><body>");

            out.println("<h2>Domine Blood Bank</h2>");

            out.println("<h3 style='color:red'>Invalid username or password!</h3>");

            out.println("<h3>Donor Login</h3>");

            out.println("<form action='LoginServlet' method='post'>");

            out.println("Username: <input type='text' name='username' required><br><br>");

            out.println("Password: <input type='password' name='password' required><br><br>");

            out.println("<input type='submit' value='Login'>");

            out.println("</form>");

            out.println("<a href='signup.html'>New Donor? Sign Up</a>");

            out.println("<footer>Register Number: YOUR REGISTER NUMBER</footer>");

            out.println("</body></html>");
        }
    }

protected void doGet(HttpServletRequest request,
        HttpServletResponse response)
throws ServletException, IOException {

HttpSession session = request.getSession(false);

if (session != null) {
session.invalidate();
}

response.sendRedirect("login.html");
}
}

