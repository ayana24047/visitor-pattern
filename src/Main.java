public class Main {
    public static void main(String[] args) {
        // Create products
        Product book = createBook();
        Product electronics = createElectronics();

        // Calculate total price
        double totalPrice = calculateTotalPrice(book, electronics);
        System.out.println("Total Price: " + totalPrice);

        // Calculate total discount
        double totalDiscount = calculateTotalDiscount(book, electronics);
        System.out.println("Total Discount: " + totalDiscount);
    }

    private static Product createBook() {
        return new Book(50);  // Create a book with price 50
    }

    private static Product createElectronics() {
        return new Electronics(200);  // Create electronics with price 200
    }

    private static double calculateTotalPrice(Product... products) {
        PriceCalculator priceCalculator = new PriceCalculator();
        for (Product product : products) {
            product.accept(priceCalculator);  // Apply visitor to each product
        }
        return priceCalculator.getTotalPrice();
    }

    private static double calculateTotalDiscount(Product... products) {
        DiscountVisitor discountVisitor = new DiscountVisitor();
        for (Product product : products) {
            product.accept(discountVisitor);  // Apply visitor to each product
        }
        return discountVisitor.getTotalDiscount();
    }
}
