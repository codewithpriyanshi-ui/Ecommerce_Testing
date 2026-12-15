package Ecommerce;

public class Product {

    private String productName;
    private double price;

    // Default Constructor
    public Product() {
    }

    // Parameterized Constructor
    public Product(String productName, double price) {
        this.productName=productName;
        this.price=price;
    }

    // Getters and Setters
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName=productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price=price;
    }
}
