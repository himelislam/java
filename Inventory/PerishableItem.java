
import java.time.LocalDate;

public class PerishableItem extends InventoryItem {
    private LocalDate expirationDate;

    public PerishableItem(int itemID, String itemName, double initialQuantity, LocalDate expirationDate ){
        super(itemID, itemName, initialQuantity);
        this.expirationDate= expirationDate;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    @Override
    public void removeStock(double amount){
        LocalDate today = LocalDate.now();
        if(today.isAfter(expirationDate)){
            System.out.println("Cannot remove stock: item expired on " + expirationDate);
        }else{
            super.removeStock(amount);
        }
    }

}
