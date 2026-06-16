package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class PlaceOrderServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userEmail") == null) {
            response.sendRedirect("login.html?error=loginrequired");
            return;
        }
        List<String[]> cart = (List<String[]>) session.getAttribute("cart");
        String userEmail = (String) session.getAttribute("userEmail");
        // TODO: Save the cart to database here
        session.removeAttribute("cart");
        response.sendRedirect("order-success.html");
    }
}
