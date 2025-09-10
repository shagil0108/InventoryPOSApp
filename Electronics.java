package EXP;

public class Electronics extends Product {
    private int warrantyMonths;
    private double gstRate;

    public Electronics(int id, String name, double basePrice, int stockQty,
                       int warrantyMonths, double gstRate) {
        super(id, name, basePrice, stockQty);
        this.warrantyMonths = warrantyMonths;
        this.gstRate = gstRate;
    }

    // Method Overriding
    public double getFinalPrice() {
        double tax = basePrice * gstRate / 100;
        return basePrice + tax;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }
}
