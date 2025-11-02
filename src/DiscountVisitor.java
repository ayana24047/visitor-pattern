// Visitor for applying discounts to products
public class DiscountVisitor implements Visitor {
    private double totalDiscount;

    // Method to apply a 10% discount on books
    @Override
    public void visit(Book book) {
        totalDiscount += book.getPrice() * 0.1;  // 10% discount
    }

    // Method to apply a 5% discount on electronics
    @Override
    public void visit(Electronics electronics) {
        totalDiscount += electronics.getPrice() * 0.05;  // 5% discount
    }

    // Get the total discount applied
    public double getTotalDiscount() {
        return totalDiscount;
    }
}
