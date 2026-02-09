
     class Clothingproduct extends Product {

        String size;

        public Clothingproduct(double price, String name, String size) {
            super(price, name);
            this.size = size;
        }

        @Override
        double finalPrice()
        {
            return price + 20;
        }

        @Override
        double applyDiscount(double percent) {
            double discount = finalPrice() - (finalPrice() * 10 / 100);
            return discount;
        }

        boolean isLargeSize() {
            return (size.equals("l") || size.equals("xl"));
        }

        @Override
        void printDetails() {
            super.printDetails();
            System.out.println("Size: " + size);
            System.out.println("large size: " + isLargeSize());
        }
    }


