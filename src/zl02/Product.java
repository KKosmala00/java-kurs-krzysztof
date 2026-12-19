package zl02;

public class Product {
    private final String name;
    private final int price;
    private final String category;

    public Product(String name, int price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getDescription(){
        return "Nazwa produktu: " + this.name + " , Cena: " + this.price + " zł " + "Kategoria: " + this.category;
    }
}
