// FoodItem model

package model;

public class FoodItem {
    private int itemId;
    private String itemName;
    private String description;
    private double price;
    private int categoryId;
    private boolean availability;
    
    // Constructors
    public FoodItem() {}
    
    public FoodItem(int itemId, String itemName, String description, 
                    double price, int categoryId, boolean availability) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.description = description;
        this.price = price;
        this.categoryId = categoryId;
        this.availability = availability;
    }
    
    // Getters and Setters
    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }
    
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    
    public boolean isAvailability() { return availability; }
    public void setAvailability(boolean availability) { this.availability = availability; }
    
    @Override
    public String toString() {
        return "FoodItem{" +
                "itemId=" + itemId +
                ", itemName='" + itemName + '\'' +
                ", price=" + price +
                ", availability=" + availability +
                '}';
    }
}
