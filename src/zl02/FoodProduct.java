package zl02;

public class FoodProduct  extends Product {
    String expiryDate;

    public FoodProduct(String name, int price, String category, String expiryDate) {
        super(name, price, category);
        this.expiryDate = expiryDate;
    }

    public String getDescription() {
        return super.getDescription() + "termin ważności: " + this.expiryDate;
    }
}