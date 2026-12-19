package zl02;

public class Electronics  extends Product{
    int warranty;

    public Electronics(String name, int price, String category, int warranty) {
        super(name, price, category);
        this.warranty = warranty;
    }
    public String getDescription(){
        return super.getDescription() + " gwarancja: " +  this.warranty + " lata";
    }
}
