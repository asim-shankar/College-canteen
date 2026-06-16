package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        // Accept any login for testing
        boolean valid = true; // This will allow ANY email/password combination
        
        if (valid) {
            HttpSession session = request.getSession(true);
            session.setAttribute("userEmail", email);
            response.sendRedirect("menu.html");
        } else {
            response.sendRedirect("login.html?error=invalid");
        }
    }
}
