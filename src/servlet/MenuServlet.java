package servlet;

import dao.FoodItemDAO;
import model.FoodItem;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.List;

public class MenuServlet extends HttpServlet {
    private FoodItemDAO foodItemDAO = new FoodItemDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<FoodItem> items = foodItemDAO.getAllFoodItems();
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        out.print("[");
        for (int i = 0; i < items.size(); i++) {
            FoodItem item = items.get(i);
            out.printf("{\"id\":%d,\"name\":\"%s\",\"price\":%.2f,\"description\":\"%s\"}",
                item.getItemId(), item.getItemName(), item.getPrice(), item.getDescription());
            if (i < items.size() - 1) out.print(",");
        }
        out.print("]");
    }
}
