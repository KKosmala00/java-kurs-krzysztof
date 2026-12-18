package zl02;

public class Product {
    private String name;
    private int price;
    private String category;

    public Product(String name, int price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getDescription(){
        return "Nazwa produktu: " + this.name + " , Cena: " + this.price + " zł " + "Kategoria: " + this.category;
    }
}
