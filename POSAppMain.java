package EXP;


import java.util.*;

public class POSAppMain {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();

        Electronics laptop = new Electronics(1, "Laptop", 50000, 10, 24, 18);
        Grocery rice = new Grocery(2, "Rice", 50, 100, "2025-12-31", "kg", false);
        Grocery milk = new Grocery(3, "Milk", 30, 10, "2025-09-15", "litre", true);

        manager.addProduct(laptop);
        manager.addProduct(rice);
        manager.addProduct(milk);

        manager.showAllProducts();

        Map<Product, Integer> cart = new HashMap<>();
        cart.put(laptop, 1);
        cart.put(milk, 2);
        cart.put(rice, 5);

        manager.generateBill(cart);
        manager.lowStockReport();
        manager.dailySalesReport();
    }
}
