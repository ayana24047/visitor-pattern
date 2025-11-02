// Visitor for calculating the price of products
public class PriceCalculator implements Visitor {
    private double totalPrice;

    // Method to process a book
    @Override
    public void visit(Book book) {
        totalPrice += book.getPrice();
    }

    // Method to process electronics
    @Override
    public void visit(Electronics electronics) {
        totalPrice += electronics.getPrice();
    }

    // Get the total price of all products
    public double getTotalPrice() {
        return totalPrice;
    }
}
