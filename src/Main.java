import dao.FoodItemDAO;
import dao.OrderDAO;
import dao.UserDAO;
import model.FoodItem;
import model.Order;
import model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static FoodItemDAO foodItemDAO = new FoodItemDAO();
    private static OrderDAO orderDAO = new OrderDAO();
    private static UserDAO userDAO = new UserDAO();
    private static Scanner scanner = new Scanner(System.in);
    private static User currentUser = null;
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  COLLEGE CANTEEN FOOD ORDERING SYSTEM  ");
        System.out.println("========================================\n");
        
        // Main menu loop
        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else {
                if ("admin".equals(currentUser.getRole())) {
                    showAdminMenu();
                } else {
                    showStudentMenu();
                }
            }
        }
    }
    
    private static void showLoginMenu() {
        System.out.println("\n1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.print("Choose option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();  // Consume newline
        
        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                register();
                break;
            case 3:
                System.out.println("Thank you for using our system!");
                System.exit(0);
            default:
                System.out.println("Invalid option!");
        }
    }
    
    private static void login() {
        System.out.print("\nEmail: ");
        String email = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        currentUser = userDAO.loginUser(email, password);
        
        if (currentUser != null) {
            System.out.println("\nWelcome, " + currentUser.getName() + "!");
        } else {
            System.out.println("Invalid credentials!");
        }
    }
    
    private static void register() {
        System.out.println("\n=== REGISTRATION ===");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("Role (student/admin): ");
        String role = scanner.nextLine();
        
        User user = new User(0, name, email, phone, role, password);
        
        if (userDAO.registerUser(user)) {
            System.out.println("Registration successful! Please login.");
        } else {
            System.out.println("Registration failed!");
        }
    }
    
    private static void showStudentMenu() {
        System.out.println("\n========== STUDENT MENU ==========");
        System.out.println("1. View Menu");
        System.out.println("2. Place Order");
        System.out.println("3. View My Orders");
        System.out.println("4. Logout");
        System.out.print("Choose option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                viewMenu();
                break;
            case 2:
                placeOrder();
                break;
            case 3:
                viewOrders();
                break;
            case 4:
                currentUser = null;
                System.out.println("Logged out successfully!");
                break;
            default:
                System.out.println("Invalid option!");
        }
    }
    
    private static void showAdminMenu() {
        System.out.println("\n========== ADMIN MENU ==========");
        System.out.println("1. View Menu");
        System.out.println("2. Add Food Item");
        System.out.println("3. Update Food Item");
        System.out.println("4. Delete Food Item");
        System.out.println("5. View All Orders");
        System.out.println("6. Update Order Status");
        System.out.println("7. Logout");
        System.out.print("Choose option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                viewMenu();
                break;
            case 2:
                addFoodItem();
                break;
            case 3:
                updateFoodItem();
                break;
            case 4:
                deleteFoodItem();
                break;
            case 5:
                viewAllOrders();
                break;
            case 6:
                updateOrderStatus();
                break;
            case 7:
                currentUser = null;
                System.out.println("Logged out successfully!");
                break;
            default:
                System.out.println("Invalid option!");
        }
    }
    
    private static void viewMenu() {
        System.out.println("\n========================================");
        System.out.println("              MENU");
        System.out.println("========================================");
        List<FoodItem> items = foodItemDAO.getAllFoodItems();
        
        if (items.isEmpty()) {
            System.out.println("No items available.");
            return;
        }
        
        String[] categories = {"", "Beverages", "Snacks", "Main Course", "Desserts"};
        
        for (int i = 1; i <= 4; i++) {
            List<FoodItem> categoryItems = foodItemDAO.getFoodItemsByCategory(i);
            if (!categoryItems.isEmpty()) {
                System.out.println("\n--- " + categories[i] + " ---");
                for (FoodItem item : categoryItems) {
                    System.out.printf("[%d] %s - ₹%.2f\n", 
                        item.getItemId(), 
                        item.getItemName(), 
                        item.getPrice());
                    System.out.println("    " + item.getDescription());
                }
            }
        }
    }
    
    private static void placeOrder() {
        List<FoodItem> cart = new ArrayList<>();
        List<Integer> quantities = new ArrayList<>();
        double totalAmount = 0;
        
        System.out.println("\n=== PLACE ORDER ===");
        
        while (true) {
            System.out.print("Enter Item ID (0 to finish): ");
            int itemId = scanner.nextInt();
            
            if (itemId == 0) break;
            
            FoodItem item = foodItemDAO.getFoodItemById(itemId);
            if (item == null) {
                System.out.println("Item not found!");
                continue;
            }
            
            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();
            
            cart.add(item);
            quantities.add(quantity);
            totalAmount += item.getPrice() * quantity;
            
            System.out.println("✓ Added to cart: " + item.getItemName());
        }
        
        if (cart.isEmpty()) {
            System.out.println("No items in cart!");
            return;
        }
        
        // Display cart summary
        System.out.println("\n--- Cart Summary ---");
        for (int i = 0; i < cart.size(); i++) {
            FoodItem item = cart.get(i);
            int quantity = quantities.get(i);
            double subtotal = item.getPrice() * quantity;
            System.out.printf("%s x%d = ₹%.2f\n", item.getItemName(), quantity, subtotal);
        }
        System.out.printf("\nTotal Amount: ₹%.2f\n", totalAmount);
        
        System.out.print("\nConfirm order? (yes/no): ");
        String confirm = scanner.next();
        
        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println("Order cancelled!");
            return;
        }
        
        // Create order
        int orderId = orderDAO.createOrder(currentUser.getUserId(), totalAmount);
        
        if (orderId > 0) {
            // Add order items
            for (int i = 0; i < cart.size(); i++) {
                FoodItem item = cart.get(i);
                int quantity = quantities.get(i);
                double subtotal = item.getPrice() * quantity;
                orderDAO.addOrderItem(orderId, item.getItemId(), quantity, subtotal);
            }
            
            System.out.println("\n✓ Order placed successfully!");
            System.out.println("Order ID: #" + orderId);
            System.out.println("Status: Pending");
        } else {
            System.out.println("Failed to place order!");
        }
    }
    
    private static void viewOrders() {
        List<Order> orders = orderDAO.getOrdersByUserId(currentUser.getUserId());
        
        if (orders.isEmpty()) {
            System.out.println("\nNo orders found!");
            return;
        }
        
        System.out.println("\n========== YOUR ORDERS ==========");
        for (Order order : orders) {
            System.out.printf("\nOrder #%d\n", order.getOrderId());
            System.out.printf("Date: %s\n", order.getOrderDate());
            System.out.printf("Amount: ₹%.2f\n", order.getTotalAmount());
            System.out.printf("Status: %s\n", order.getStatus().toUpperCase());
            System.out.println("----------------------------------");
        }
        
        System.out.print("\nView details of order ID (0 to skip): ");
        int orderId = scanner.nextInt();
        
        if (orderId > 0) {
            orderDAO.displayOrderDetails(orderId);
        }
    }
    
    private static void addFoodItem() {
        System.out.println("\n=== ADD NEW FOOD ITEM ===");
        
        System.out.print("Item Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Description: ");
        String description = scanner.nextLine();
        
        System.out.print("Price: ");
        double price = scanner.nextDouble();
        
        System.out.println("\nCategories:");
        System.out.println("1. Beverages");
        System.out.println("2. Snacks");
        System.out.println("3. Main Course");
        System.out.println("4. Desserts");
        System.out.print("Select Category (1-4): ");
        int categoryId = scanner.nextInt();
        
        FoodItem item = new FoodItem(0, name, description, price, categoryId, true);
        
        if (foodItemDAO.addFoodItem(item)) {
            System.out.println("\n✓ Food item added successfully!");
        } else {
            System.out.println("Failed to add food item!");
        }
    }
    
    private static void updateFoodItem() {
        System.out.print("\nEnter Item ID to update: ");
        int itemId = scanner.nextInt();
        scanner.nextLine();
        
        FoodItem item = foodItemDAO.getFoodItemById(itemId);
        if (item == null) {
            System.out.println("Item not found!");
            return;
        }
        
        System.out.println("\nCurrent: " + item.getItemName());
        System.out.print("New name (or press Enter to keep): ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) item.setItemName(name);
        
        System.out.print("New price (or 0 to keep): ");
        double price = scanner.nextDouble();
        if (price > 0) item.setPrice(price);
        
        System.out.print("Available? (true/false): ");
        boolean availability = scanner.nextBoolean();
        item.setAvailability(availability);
        
        if (foodItemDAO.updateFoodItem(item)) {
            System.out.println("\n✓ Food item updated successfully!");
        } else {
            System.out.println("Failed to update food item!");
        }
    }
    
    private static void deleteFoodItem() {
        System.out.print("\nEnter Item ID to delete: ");
        int itemId = scanner.nextInt();
        
        if (foodItemDAO.deleteFoodItem(itemId)) {
            System.out.println("\n✓ Food item deleted successfully!");
        } else {
            System.out.println("Failed to delete food item!");
        }
    }
    
    private static void viewAllOrders() {
        List<Order> orders = orderDAO.getAllOrders();
        
        if (orders.isEmpty()) {
            System.out.println("\nNo orders found!");
            return;
        }
        
        System.out.println("\n========== ALL ORDERS ==========");
        for (Order order : orders) {
            System.out.printf("\nOrder #%d | User ID: %d\n", 
                order.getOrderId(), order.getUserId());
            System.out.printf("Date: %s\n", order.getOrderDate());
            System.out.printf("Amount: ₹%.2f\n", order.getTotalAmount());
            System.out.printf("Status: %s\n", order.getStatus().toUpperCase());
            System.out.println("----------------------------------");
        }
    }
    
    private static void updateOrderStatus() {
        System.out.print("\nEnter Order ID: ");
        int orderId = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("\nStatus options:");
        System.out.println("1. pending");
        System.out.println("2. confirmed");
        System.out.println("3. preparing");
        System.out.println("4. ready");
        System.out.println("5. completed");
        System.out.println("6. cancelled");
        System.out.print("Enter new status: ");
        String status = scanner.nextLine();
        
        if (orderDAO.updateOrderStatus(orderId, status)) {
            System.out.println("\n✓ Order status updated successfully!");
        } else {
            System.out.println("Failed to update order status!");
        }
    }
}
