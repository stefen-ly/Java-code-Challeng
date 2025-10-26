package co.istad.ex3;

public class Main{
    public static void main(String[] args) {
        ProductInStock[] products = {
                new ProductInStock("P001", "Keyboard", 10),
                new ProductInStock("P002", "Mouse", 0),
                new ProductInStock("P003", "Monitor", 5),
                new ProductInStock("P004", "Case", 0),
                new ProductInStock("P005", "Laptop", 3)
        };

        System.out.println("Products in stock:");
        for (ProductInStock product : products) {
                product.displayInfo();
        }
    }
}
