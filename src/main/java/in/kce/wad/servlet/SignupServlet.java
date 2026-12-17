
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User user = new User(username, password, email);
        UserDAO dao = new UserDAO();

        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        if (dao.register(user)) {
            out.println("<h2>Sign-up successful!</h2>");
            out.println("<a href='login.html'>Login Here</a>");
        } else {
            out.println("<h2>Username already exists or registration failed.</h2>");
            out.println("<a href='signup.html'>Try Again</a>");
        }

        out.println("<hr>");
        out.println("Register Number: YOUR REGISTER NUMBER<br>");
        out.println("Server Time: " + new java.util.Date());

        out.println("</body></html>");
    }
}
