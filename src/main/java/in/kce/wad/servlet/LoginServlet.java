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

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final String REG_NO = "YOUR_REG_NO";
    private static final int MAX_ATTEMPTS = 3;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession(true);

        // Count failed attempts stored in the session
        Integer failed = (Integer) session.getAttribute("failedAttempts");
        if (failed == null) {
            failed = 0;
        }

        // Lock the account after too many failures
        if (failed >= MAX_ATTEMPTS) {
            out.println("<html><head><link rel='stylesheet' href='css/style.css'></head><body>");
            out.println("<h2 style='color:red'>Account locked after " + MAX_ATTEMPTS
                    + " failed attempts. Close the browser to try again.</h2>");
            printFooter(out);
            return;
        }

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        boolean valid;
        try {
            valid = new UserDAO().login(username, password);
        } catch (SQLException e) {
            out.println("<html><head><link rel='stylesheet' href='css/style.css'></head><body>");
            out.println("<h2 style='color:red'>Database error. Please try again later.</h2>");
            printFooter(out);
            return;
        }

        if (valid) {
            session.setAttribute("username", username);
            session.setAttribute("failedAttempts", 0);
            response.sendRedirect("WelcomeServlet");
            return;
        }

        // Wrong credentials: count the failure and show the form again
        failed++;
        session.setAttribute("failedAttempts", failed);

        out.println("<html><head><title>Candidate Login</title>");
        out.println("<link rel='stylesheet' href='css/style.css'></head><body>");
        out.println("<h2 style='color:red'>Invalid username or password. Attempts left: "
                + (MAX_ATTEMPTS - failed) + "</h2>");
        printLoginForm(out);
        printFooter(out);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("login.html");
    }

    // Login form with a "Show password" checkbox, so the typed characters can be checked
    private void printLoginForm(PrintWriter out) {
        out.println("<h2>Placement Cell - Login</h2>");
        out.println("<form action='LoginServlet' method='post'>");
        out.println("<p>Username: <input type='text' name='username' required></p>");
        out.println("<p>Password: <input type='password' id='pwd' name='password' required></p>");
        out.println("<p><label><input type='checkbox' id='showPwd'> Show password</label></p>");
        out.println("<input type='submit' value='Login'>");
        out.println("</form>");
        out.println("<script>");
        out.println("document.getElementById('showPwd').addEventListener('change', function () {");
        out.println("  document.getElementById('pwd').type = this.checked ? 'text' : 'password';");
        out.println("});");
        out.println("</script>");
    }

    private void printFooter(PrintWriter out) {
        out.println("<hr>");
        out.println("<p> Server Time: " + new Date() + "</p>");
        out.println("</body></html>");
    }
}