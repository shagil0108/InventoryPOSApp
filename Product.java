package EXP;
import java.util.*;

abstract class Product {
    protected int id;
    protected String name;
    protected double basePrice;
    protected int stockQty;

    public Product(int id, String name, double basePrice, int stockQty) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.stockQty = stockQty;
    }

    public int getStockQty() {
        return stockQty;
    }

    public void addStock(int qty) {
        this.stockQty += qty;
    }

    public void reduceStock(int qty) {
        if (qty <= stockQty) stockQty -= qty;
        else System.out.println("Not enough stock for " + name);
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double priceAfterDiscount(double percent) {
        return basePrice - (basePrice * percent / 100);
    }

    public double priceAfterDiscount(String couponCode) {
        if (couponCode.equals("SAVE10")) return priceAfterDiscount(10);
        else if (couponCode.equals("SAVE20")) return priceAfterDiscount(20);
        else return basePrice;
    }

    public abstract double getFinalPrice();

    public String toString() {
        return id + " | " + name + " | Base: " + basePrice + " | Stock: " + stockQty;
    }
}
