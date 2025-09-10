package EXP;

import java.util.*;

public class InventoryManager {
    private List<Product> productList = new ArrayList<>();
    private List<String> salesReport = new ArrayList<>();

    public void addProduct(Product p) {
        productList.add(p);
        System.out.println("Added: " + p.getName());
    }

    public void removeProduct(int id) {
        productList.removeIf(p -> p.getId() == id);
    }

    public Product findProduct(int id) {
        for (Product p : productList) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public void updateStock(int id, int qty) {
        Product p = findProduct(id);
        if (p != null) {
            p.addStock(qty);
        }
    }

    public void generateBill(Map<Product, Integer> cart) {
        double total = 0;
        System.out.println("\n===== BILL =====");
        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            Product p = entry.getKey();
            int qty = entry.getValue();
            double price = p.getFinalPrice() * qty;
            total += price;
            p.reduceStock(qty);
            System.out.println(p.getName() + " x " + qty + " = " + price);
        }
        System.out.println("TOTAL: " + total);
        salesReport.add("Sale: " + total + " at " + new Date());
    }

    public void lowStockReport() {
        System.out.println("\n--- Low Stock Report ---");
        for (Product p : productList) {
            if (p.getStockQty() < 5) {
                System.out.println(p.getName() + " | Stock: " + p.getStockQty());
            }
        }
    }

    public void dailySalesReport() {
        System.out.println("\n--- Daily Sales Report ---");
        for (String s : salesReport) {
            System.out.println(s);
        }
    }

    public void showAllProducts() {
        System.out.println("\n--- Inventory ---");
        for (Product p : productList) {
            System.out.println(p);
        }
    }
}
