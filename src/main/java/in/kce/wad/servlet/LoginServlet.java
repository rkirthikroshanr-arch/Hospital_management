
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kce.wad.dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            PrintWriter out = response.getWriter();

            out.println("<html><body>");
            out.println("<h2>Invalid username or password!</h2>");
            out.println("<a href='login.html'>Try Again</a>");
            out.println("<hr>");
            out.println("Register Number: YOUR REGISTER NUMBER<br>");
            out.println("Server Time: " + new java.util.Date());
            out.println("</body></html>");
        }
    }
}
