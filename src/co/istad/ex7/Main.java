package co.istad.ex7;

public class Main {
    public static void main(String[] args) {
        StockItem[] items = new StockItem[3];

        items[0] = new StockItem("I001", "Keyboard", 10);
        items[1] = new StockItem("I002", "Mouse", 0);
        items[2] = new StockItem("I003", "Monitor", 5);

        for(StockItem item : items){
            item.displayProduct();
        }

        System.out.println();
        items[0].stockIn(20);
        items[1].stockIn(20);
        items[2].stockOut(5);

        System.out.println();
        System.out.println("Update Stock");
        for (StockItem item : items){
            item.displayProduct();
        }
    }
}
