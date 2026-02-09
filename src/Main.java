public class Main {
    public static void main(String[] args) {

        Product[] products = new Product[2];

        products[0] = new Electronicproduct(3000, "laptop", 3);
        products[1] = new Clothingproduct(500, "jacket", "l");

        for (int i = 0; i < products.length; i++) {
            products[i].printDetails();
            System.out.println("-------------------");
        }
    }
}
