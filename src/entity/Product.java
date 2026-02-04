package entity;

public class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;
    private String categoryName;

    public Product(int id, String name, double price, int quantity, String categoryName) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.categoryName = categoryName;
    }

    public int getId() { return id; }

    public String toString() {
        return id + " | " + name + " | " + price + " | Quantity: " + quantity + " | Category: " + categoryName;
    }
}