// FoodItem data access object
package dao;

import config.DatabaseConnection;
import model.FoodItem;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoodItemDAO {
    
    // Create - Add new food item
    public boolean addFoodItem(FoodItem item) {
        String sql = "INSERT INTO food_items (item_name, description, price, category_id, availability) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, item.getItemName());
            pstmt.setString(2, item.getDescription());
            pstmt.setDouble(3, item.getPrice());
            pstmt.setInt(4, item.getCategoryId());
            pstmt.setBoolean(5, item.isAvailability());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Read - Get all food items
    public List<FoodItem> getAllFoodItems() {
        List<FoodItem> foodItems = new ArrayList<>();
        String sql = "SELECT * FROM food_items WHERE availability = TRUE";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                FoodItem item = new FoodItem(
                    rs.getInt("item_id"),
                    rs.getString("item_name"),
                    rs.getString("description"),
                    rs.getDouble("price"),
                    rs.getInt("category_id"),
                    rs.getBoolean("availability")
                );
                foodItems.add(item);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return foodItems;
    }
    
    // Read - Get food item by ID
    public FoodItem getFoodItemById(int itemId) {
        String sql = "SELECT * FROM food_items WHERE item_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, itemId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new FoodItem(
                    rs.getInt("item_id"),
                    rs.getString("item_name"),
                    rs.getString("description"),
                    rs.getDouble("price"),
                    rs.getInt("category_id"),
                    rs.getBoolean("availability")
                );
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    // Update - Update food item
    public boolean updateFoodItem(FoodItem item) {
        String sql = "UPDATE food_items SET item_name = ?, description = ?, price = ?, category_id = ?, availability = ? WHERE item_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, item.getItemName());
            pstmt.setString(2, item.getDescription());
            pstmt.setDouble(3, item.getPrice());
            pstmt.setInt(4, item.getCategoryId());
            pstmt.setBoolean(5, item.isAvailability());
            pstmt.setInt(6, item.getItemId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Delete - Remove food item
    public boolean deleteFoodItem(int itemId) {
        String sql = "DELETE FROM food_items WHERE item_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, itemId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Get items by category
    public List<FoodItem> getFoodItemsByCategory(int categoryId) {
        List<FoodItem> foodItems = new ArrayList<>();
        String sql = "SELECT * FROM food_items WHERE category_id = ? AND availability = TRUE";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, categoryId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                FoodItem item = new FoodItem(
                    rs.getInt("item_id"),
                    rs.getString("item_name"),
                    rs.getString("description"),
                    rs.getDouble("price"),
                    rs.getInt("category_id"),
                    rs.getBoolean("availability")
                );
                foodItems.add(item);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return foodItems;
    }
}
