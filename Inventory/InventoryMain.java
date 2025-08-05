import java.time.LocalDate;

public class InventoryMain {
    public static void main(String[] args) {

        // 1. Create three items
        PerishableItem item1 = new PerishableItem(3001, "Fresh Milk", 20, LocalDate.now().plusDays(5));
        NonPerishableItem item2 = new NonPerishableItem(3002, "Canned Beans", 50);
        PerishableItem item3 = new PerishableItem(3003, "Yogurt", 5, LocalDate.now().minusDays(1)); // Should reset to 10

        // 2. Perform operations

        // Fresh Milk
        item1.addStock(30); // 20 + 30 = 50
        item1.removeStock(10); // 50 - 10 = 40

        // Yogurt (expired)
        item3.removeStock(5); // Should fail

        // Canned Beans
        item2.addStock(20); // 50 + 20 = 70
        item2.removeStock(5); // 70 - 5 = 65

        // 3. Print details
        System.out.println("Item 1: " + item1.getItemName() + " (ID: " + item1.getItemID() + "), Qty: " + item1.getQuantity() + ", Expires: " + item1.getExpirationDate());
        System.out.println("Item 2: " + item2.getItemName() + " (ID: " + item2.getItemID() + "), Qty: " + item2.getQuantity());
        System.out.println("Item 3: " + item3.getItemName() + " (ID: " + item3.getItemID() + "), Qty: " + item3.getQuantity() + ", Expires: " + item3.getExpirationDate());

        // 4. Display warehouse metrics
        System.out.println("Total items: " + InventoryItem.getTotalItems());
        System.out.println("Total inventory count: " + InventoryItem.getTotalInventoryCount());
    }
}
