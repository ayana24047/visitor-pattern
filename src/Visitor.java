// Visitor interface that contains methods for each product type
public interface Visitor {
    void visit(Book book);        // Method for processing a book
    void visit(Electronics electronics);  // Method for processing electronics
}
