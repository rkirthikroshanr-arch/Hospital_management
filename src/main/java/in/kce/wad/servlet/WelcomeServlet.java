
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }

        UserDAO dao = new UserDAO();
        List<User> users = dao.getAllUsers();

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Welcome, "
                + session.getAttribute("username") + "!</h2>");

        out.println("<h3>Registered Hospital Users</h3>");
        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr><th>ID</th><th>Username</th><th>Email</th></tr>");

        for (User u : users) {
            out.println("<tr>");
            out.println("<td>" + u.getId() + "</td>");
            out.println("<td>" + u.getUsername() + "</td>");
            out.println("<td>" + u.getEmail() + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");
        out.println("<br><a href='LogoutServlet'>Logout</a>");

        out.println("<hr>");
        out.println("Register Number: YOUR REGISTER NUMBER<br>");
        out.println("Server Time: " + new java.util.Date());

        out.println("</body></html>");
    }
}
