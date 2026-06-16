package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

public class CartServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userEmail") == null) {
            response.sendRedirect("login.html?error=loginrequired");
            return;
        }
        
        List<String[]> cart = (List<String[]>) session.getAttribute("cart");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Generate modern HTML
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Your Cart - College Canteen</title>");
        out.println("<link rel='stylesheet' href='styles.css'>");
        out.println("<link href='https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap' rel='stylesheet'>");
        out.println("<style>");
        out.println(".cart-container { max-width: 800px; margin: 40px auto; padding: 0 20px; }");
        out.println(".cart-card { background: #fff; border-radius: 16px; padding: 30px; box-shadow: 0 4px 16px rgba(0,0,0,0.08); margin-bottom: 20px; }");
        out.println(".cart-item { display: flex; justify-content: space-between; align-items: center; padding: 15px 0; border-bottom: 1px solid #f0f0f0; }");
        out.println(".cart-item:last-child { border-bottom: none; }");
        out.println(".item-name { font-size: 1.1rem; font-weight: 600; color: #1c1c1c; }");
        out.println(".item-price { font-size: 1.2rem; color: #fc8019; font-weight: 700; }");
        out.println(".cart-total { display: flex; justify-content: space-between; padding: 20px 0; font-size: 1.4rem; font-weight: 700; color: #1c1c1c; }");
        out.println(".empty-cart { text-align: center; padding: 60px 20px; }");
        out.println(".empty-cart-icon { font-size: 5rem; margin-bottom: 20px; opacity: 0.3; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        
        // Navbar
        out.println("<nav class='navbar'>");
        out.println("<h1>🍽️ College Canteen</h1>");
        out.println("<div class='nav-links'>");
        out.println("<a href='menu.html'>Menu</a>");
        out.println("<a href='index.html'>Home</a>");
        out.println("</div>");
        out.println("</nav>");
        
        out.println("<div class='cart-container'>");
        out.println("<div class='cart-card'>");
        out.println("<h2 style='color: #1c1c1c; margin-bottom: 20px;'>Your Cart</h2>");
        
        int total = 0;
        if (cart != null && !cart.isEmpty()) {
            for (String[] entry : cart) {
                out.println("<div class='cart-item'>");
                out.println("<span class='item-name'>" + entry[0] + "</span>");
                out.println("<span class='item-price'>₹" + entry[1] + "</span>");
                out.println("</div>");
                total += Integer.parseInt(entry[1]);
            }
            
            out.println("<div class='cart-total'>");
            out.println("<span>Total:</span>");
            out.println("<span style='color: #fc8019;'>₹" + total + "</span>");
            out.println("</div>");
            
            out.println("<form method='post' action='placeOrder' style='text-align: center; margin-top: 20px;'>");
            out.println("<button type='submit' class='btn-add' style='padding: 14px 40px; font-size: 1.1rem;'>Place Order</button>");
            out.println("</form>");
        } else {
            out.println("<div class='empty-cart'>");
            out.println("<div class='empty-cart-icon'>🛒</div>");
            out.println("<h3 style='color: #666; margin-bottom: 20px;'>Your cart is empty</h3>");
            out.println("<a href='menu.html' class='btn-add'>Browse Menu</a>");
            out.println("</div>");
        }
        
        out.println("</div>");
        out.println("</div>");
        
        // Footer
        out.println("<footer>");
        out.println("<p>&copy; 2025 College Canteen | Enjoy your meal!</p>");
        out.println("</footer>");
        
        out.println("</body>");
        out.println("</html>");
    }
}
