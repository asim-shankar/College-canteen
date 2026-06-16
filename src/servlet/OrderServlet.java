package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class OrderServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userEmail") == null) {
            response.sendRedirect("login.html?error=loginrequired");
            return;
        }
        String item = request.getParameter("item");
        String price = request.getParameter("price");
        if (item != null && price != null) {
            List<String[]> cart = (List<String[]>) session.getAttribute("cart");
            if (cart == null) cart = new ArrayList<>();
            cart.add(new String[]{item, price});
            session.setAttribute("cart", cart);
        }
        response.sendRedirect("menu.html?added=" + item);
    }
}
