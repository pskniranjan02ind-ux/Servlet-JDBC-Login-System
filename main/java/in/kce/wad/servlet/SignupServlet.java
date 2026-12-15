package in.kce.wad.servlet;




import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import in.kce.wad.model.User;
import in.kce.wad.dao.UserDAO;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        User u = new User();

        u.setUsername(request.getParameter("username"));
        u.setPassword(request.getParameter("password"));
        u.setEmail(request.getParameter("email"));

        UserDAO dao = new UserDAO();

        out.println("<html><body>");
        out.println("<h2>Domine Blood Bank</h2>");

        if (dao.register(u)) {
            out.println("<h3>Sign-up successful!</h3>");
            out.println("<a href='login.html'>Login Here</a>");
        } else {
            out.println("<h3>Username already exists or registration failed.</h3>");
            out.println("<a href='index.html'>Try Again</a>");
        }

        out.println("<footer>Register Number: YOUR REGISTER NUMBER</footer>");
        out.println("</body></html>");
    }
}
