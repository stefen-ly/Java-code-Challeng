package co.istad.ex7;

public class StockItem {
    String itemCode;
    String itemName;
    int quantity;

    public StockItem(String itemCode, String itemName, int quantity) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.quantity = quantity;
    }

    public void stockIn(int amount){
        if (amount <= 0 ){
            System.out.println("Invalid Amount in stock");
            return;
        }

        quantity += amount;
        System.out.println("Add " + amount + " to " + itemName + " | New Quantity: " + quantity + " to stock");
    }

    public void stockOut(int amount){
        if (amount <= 0){
            System.out.println("Invalid Amount in stock");
            return;
        }
        if (quantity < amount){
            System.out.println("Invalid Quantity in stock" + itemName + "!");
        }
        else {
            quantity -= amount;
            System.out.println("Removed " + amount + " from " + itemName + " | New Quantity: " + quantity + " to stock");
        }
    }

    public boolean isAvailable(){
        return quantity > 0;
    }

    public void displayProduct(){
        if (!isAvailable()) return;
        System.out.println("Item " + itemCode + " is available"
        + " with " + quantity + "unit of " + itemName + ".");
        System.out.println("-----------------------------------");
    }

}
