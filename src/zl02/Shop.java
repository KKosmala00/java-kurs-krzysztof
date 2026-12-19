package zl02;

public class Shop {
    public static void main(String[] args) {
        Product[] products = {new Electronics("Nokia", 500, "telefon", 2),
                new Product("Wiedźmin", 50, "Książka"),
                new FoodProduct("Chleb", 3, "Pieczywo", "2027")
        };

        for (Product p : products) {
            System.out.println(p.getDescription());
        }
    }
}