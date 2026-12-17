package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final String REG_NO = "YOUR_REG_NO";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        User u = new User(
                request.getParameter("username"),
                request.getParameter("password"),
                request.getParameter("email"));

        out.println("<html><head><link rel='stylesheet' href='css/style.css'></head><body>");
        try {
            boolean ok = new UserDAO().register(u);
            if (ok) {
                out.println("<h2>Sign-up successful</h2>");
                out.println("<a href='login.html'>Go to login</a>");
            } else {
                out.println("<h2>Username already exists</h2>");
                out.println("<a href='signup.html'>Try another username</a>");
            }
        } catch (SQLException e) {
            out.println("<h2>Database error. Please try again later.</h2>");
        }

        out.println("<hr>");
        out.println("<p> Server Time: " + new Date() + "</p>");
        out.println("</body></html>");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("signup.html");
    }
}