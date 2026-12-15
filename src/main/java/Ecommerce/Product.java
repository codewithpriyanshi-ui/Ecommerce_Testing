package Ecommerce;

import java.util.ArrayList;
import java.util.List;

public class Product {

    private String productName;
    private double price;
    private List<String> availableProducts;
    private List<String> cart;

    public Product() {
        this.cart=new ArrayList<>();
        this.availableProducts=new ArrayList<>();
        availableProducts.add("Laptop");
        availableProducts.add("Smartphone");
        availableProducts.add("Headphones");
    }

    public Product(String productName, double price) {
        this();
        this.productName=productName;
        this.price=price;
    }

    // Getters & Setters
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName=productName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price=price; }

    public List<String> getCart() { return new ArrayList<>(cart); }

    // Search Product
    public String searchProduct(String name) {
        if (name == null) return null;
        for (String item : availableProducts) {
            if (item.equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    // Add to Cart
    public boolean addToCart(boolean isLoggedIn, String name) {
        if (!isLoggedIn) return false;
        String found=searchProduct(name);
        if (found != null) {
            cart.add(found);
            return true;
        }
        return false;
    }
}
