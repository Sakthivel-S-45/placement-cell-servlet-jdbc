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
import javax.servlet.http.HttpSession;

import in.kce.wad.dao.UserDAO;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final String REG_NO = "YOUR_REG_NO";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Only logged-in users can delete
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        int id;
        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException e) {
            out.println("<html><head><link rel='stylesheet' href='css/style.css'></head><body><h2>Invalid user id</h2>");
            out.println("<a href='WelcomeServlet'>Back</a>");
            printFooter(out);
            return;
        }

        try {
            boolean deleted = new UserDAO().deleteUser(id);
            if (deleted) {
                response.sendRedirect("WelcomeServlet");   // back to the list
                return;
            }
            out.println("<html><head><link rel='stylesheet' href='css/style.css'></head><body><h2>User not found</h2>");
        } catch (SQLException e) {
            out.println("<html><head><link rel='stylesheet' href='css/style.css'></head><body><h2>Database error. Please try again later.</h2>");
        }

        out.println("<a href='WelcomeServlet'>Back to list</a>");
        printFooter(out);
    }

    private void printFooter(PrintWriter out) {
        out.println("<hr>");
        out.println("<p> Server Time: " + new Date() + "</p>");
        out.println("</body></html>");
    }
}