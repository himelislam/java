public class InventoryItem {
    private int itemID;
    private String itemName;
    private double quantity;

    private static int totalItems = 0;
    private static double totalInventoryCount = 0;

    
    public InventoryItem(int itemID, String itemName, double initialQuantity) {
        this.itemID = itemID;
        this.itemName = itemName;

        if (initialQuantity < 10) {
            this.quantity = 10;
            System.out.println("Initial quantity must be at least 10. Setting quantity to 10.");
        } else {
            this.quantity = initialQuantity;
        };

        totalItems++;
        totalInventoryCount += this.quantity;
    }

    public int getItemID(){
        return itemID;
    }

    public void setItemID(int itemID) {
        this.itemID = itemID;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getQuantity() {
        return quantity;
    }

    // Stock methods
    public void addStock(double amount) {
        if (amount > 0) {
            quantity += amount;
            totalInventoryCount += amount;
        }
    }

    public void removeStock(double amount) {
        if (quantity - amount >= 10) {
            quantity -= amount;
            totalInventoryCount -= amount;
        } else {
            System.err.println("Error: Cannot reduce quantity below 10.");
        }
    }

    // Static methods
    public static int getTotalItems() {
        return totalItems;
    }

    public static double getTotalInventoryCount() {
        return totalInventoryCount;
    }
}