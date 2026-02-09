 class Electronicproduct extends Product {

    int warrantyYears;

     public Electronicproduct(double price, String name, int warrantyYears) {
         super(price, name);
         this.warrantyYears = warrantyYears;
     }

     @Override
    double finalPrice() {
        if (warrantyYears >= 2) {
            return price + 50;
        } else {
            return price + 100;
        }
    }

    @Override
    boolean isExpensive() {
        return finalPrice() > 1500;
    }

    boolean hasExtendedWarranty() {
        return warrantyYears > 2;
    }

    @Override
    void printDetails() {
        super.printDetails();
        System.out.println("Warranty Years: " + warrantyYears);
        System.out.println("Final Price: " + finalPrice());
        System.out.println("has extended: " + hasExtendedWarranty());
    }
}
