// Concrete product - Book
public class Book implements Product {
    private double price;

    // Constructor to initialize price
    public Book(double price) {
        this.price = price;
    }

    // Method to get the price of the book
    public double getPrice() {
        return price;
    }

    // Accept the visitor
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);  // Pass itself to the visitor
    }
}
