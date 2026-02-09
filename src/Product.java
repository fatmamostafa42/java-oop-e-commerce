public class Product {

    String name;
    double price;

    public Product(double price, String name) {
        this.price = price;
        this.name = name;
    }

    double finalPrice() {
        return price;
    }

    double applyDiscount(double percent) {
        return finalPrice() * (percent / 100);
    }

    boolean isExpensive() {
        return finalPrice() > 1000;
    }

    void printDetails() {
        System.out.println("Name: " + name);
        System.out.println("Price: " + finalPrice());
        System.out.println("discount: " + applyDiscount(10)); //
        System.out.println("is expensive: " + isExpensive());
    }
}
