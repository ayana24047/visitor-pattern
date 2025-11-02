// Product interface that all products will implement
public interface Product {
    void accept(Visitor visitor);  // Method for accepting the visitor
}
