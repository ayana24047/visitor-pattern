The Visitor Pattern is a structural design pattern that allows you to add new operations to an object structure (such as a collection of objects) without changing the classes of the objects. This is particularly useful when you're working with a stable object structure, but you need to frequently add new operation
This project demonstrates the Visitor Pattern used to calculate the total price and apply discounts to different product types such as Book and Electronics, without modifying the product classes themselves.

The Visitor Pattern separates operations from the classes they operate on. In this case, we can add new operations, such as tax calculation or different pricing strategies, without modifying the Book or Electronics classes.
Project Structure

Product.java: This is the interface for all products, guaranteeing that each product will have an accept(visitor: Visitor) method, which allows the visitor to process the object.

Book.java and Electronics.java: These are the concrete product classes that implement the Product interface. They have unique data, like price, and implement the accept() method to pass the object to the visitor for processing.

Visitor.java: This is the interface for the visitor, defining methods like visit(Book book) and visit(Electronics electronics). These methods describe the operations to be performed on Book and Electronics objects.

PriceCalculator.java: This is a concrete visitor that implements the Visitor interface. Its job is to loop through each product and calculate its price. The corresponding method (visit(Book) or visit(Electronics)) will be called, and the prices of these products will be added to the total price.

DiscountVisitor.java: This is another concrete visitor that applies discounts to products. For example, it may apply a 10% discount to Books and a 5% discount to Electronics. It also implements the Visitor interface.

Main.java: This is the entry point of the application, demonstrating how the Visitor Pattern works. In Main, product objects (like Book and Electronics) are created, and visitors (like PriceCalculator and DiscountVisitor) are applied to them. After the visitors are applied, the total price and total discount are printed.
<img width="888" height="682" alt="2025-11-02_18-50-43" src="https://github.com/user-attachments/assets/ad688f3b-1afe-452e-9c43-5d63d84a217d" />
