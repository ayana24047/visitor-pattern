// Concrete product - Electronics
public class Electronics implements Product {
    private double price;

    // Constructor to initialize price
    public Electronics(double price) {
        this.price = price;
    }

    // Method to get the price of electronics
    public double getPrice() {
        return price;
    }

    // Accept the visitor
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);  // Pass itself to the visitor
    }
}
