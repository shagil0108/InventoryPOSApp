package EXP;

public class Grocery extends Product {
    private String expiryDate;
    private String unitType;
    private boolean perishable;

    public Grocery(int id, String name, double basePrice, int stockQty,
                   String expiryDate, String unitType, boolean perishable) {
        super(id, name, basePrice, stockQty);
        this.expiryDate = expiryDate;
        this.unitType = unitType;
        this.perishable = perishable;
    }

    // Method Overriding
    public double getFinalPrice() {
        if (perishable) {
            return basePrice * 0.95;  // 5% discount for perishable items
        }
        return basePrice;
    }

    public String getExpiryDate() {
        return expiryDate;
    }
}
