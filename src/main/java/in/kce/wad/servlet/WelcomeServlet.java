package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.Date;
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

    private static final long serialVersionUID = 1L;
    private static final String REG_NO = "YOUR_REG_NO";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Only logged-in users can see this page
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String username = (String) session.getAttribute("username");

        out.println("<html><head><title>Welcome</title>");
        out.println("<link rel='stylesheet' href='css/style.css'></head><body>");

        try {
            UserDAO dao = new UserDAO();

            // Modification 1: show the logged-in user's email
            User me = dao.findByUsername(username);
            String myEmail = (me != null) ? me.getEmail() : "Not specified";

            out.println("<h2>Welcome, " + username + "</h2>");
            out.println("<p>Your email: " + myEmail + "</p>");

            // Show all users with a Delete link for each row (Modification 4)
            List<User> users = dao.getAllUsers();

            out.println("<table border='1' cellpadding='6'>");
            out.println("<tr><th>ID</th><th>Username</th><th>Email</th><th>Action</th></tr>");
            for (User u : users) {
                out.println("<tr><td>" + u.getId() + "</td><td>" + u.getUsername()
                        + "</td><td>" + u.getEmail()
                        + "</td><td><a href='DeleteServlet?id=" + u.getId() + "'>Delete</a></td></tr>");
            }
            out.println("</table>");

        } catch (SQLException e) {
            out.println("<p>Could not load the user list.</p>");
        }

        out.println("<hr>");
        out.println("<p> Server Time: " + new Date() + "</p>");
        out.println("</body></html>");
    }
}