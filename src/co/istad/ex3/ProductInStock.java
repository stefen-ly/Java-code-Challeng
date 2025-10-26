package co.istad.ex3;

public class ProductInStock {
    String productCode;
    String productName;
    int quantity;

    public ProductInStock(String productCode, String productName, int quantity) {
        this.productCode = productCode;
        this.productName = productName;
        this.quantity = quantity;
    }

    public boolean isInStock(){
        return quantity > 0;
    }

    public void displayInfo(){
        if (isInStock()){
            System.out.println("Code: " + productCode);
            System.out.println("Name: " + productName);
            System.out.println("Quantity: " + quantity);
        }
        System.out.println("------------------------------");
    }
}
