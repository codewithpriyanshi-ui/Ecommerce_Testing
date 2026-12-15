package Ecommerce;

import java.util.ArrayList;
import java.util.List;

public class EcommerceService {

    private String registeredEmail;
    private String registeredPassword;
    private String userName;
    private boolean loggedIn;
    private List<String> availableProducts;
    private List<String> cart;
    private double cartTotal;
    private boolean paymentCompleted;

    public EcommerceService() {
        this.loggedIn=false;
        this.cart=new ArrayList<>();
        this.cartTotal=0.0;
        this.paymentCompleted=false;
        this.availableProducts=new ArrayList<>();
        availableProducts.add("Laptop");
        availableProducts.add("Smartphone");
        availableProducts.add("Headphones");
    }

    public String getRegisteredEmail() {
        return registeredEmail;
    }

    public void setRegisteredEmail(String registeredEmail) {
        if (registeredEmail != null && registeredEmail.contains("@")) {
            this.registeredEmail=registeredEmail;
        }
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName=userName;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public List<String> getCart() {
        return new ArrayList<>(cart);
    }

    public double getCartTotal() {
        return cartTotal;
    }

    public boolean isPaymentCompleted() {
        return paymentCompleted;
    }

    public boolean registerUser(String name, String email, String password) {
        if (name == null || name.isEmpty() || email == null || !email.contains("@") || password == null || password.length() < 4) {
            return false;
        }
        if (email.equalsIgnoreCase(this.registeredEmail)) {
            return false;
        }
        setUserName(name);
        setRegisteredEmail(email);
        this.registeredPassword=password;
        return true;
    }

    public boolean login(String email, String password) {
        if (email != null && password != null &&
            email.equalsIgnoreCase(this.registeredEmail) &&
            password.equals(this.registeredPassword)) {
            this.loggedIn=true;
            return true;
        }
        this.loggedIn=false;
        return false;
    }

    public String searchProduct(String productName) {
        if (productName == null) {
            return null;
        }
        for (String product : availableProducts) {
            if (product.equalsIgnoreCase(productName)) {
                return product;
            }
        }
        return null;
    }

    public boolean addToCart(String productName) {
        if (!isLoggedIn()) {
            return false;
        }
        String found=searchProduct(productName);
        if (found != null) {
            cart.add(found);
            cartTotal+=50000.0;
            return true;
        }
        return false;
    }

    public boolean processPayment(String paymentMethod, double amount) {
        if (!isLoggedIn() || cart.isEmpty() || paymentMethod == null || paymentMethod.isEmpty()) {
            return false;
        }
        if (amount >= this.cartTotal) {
            this.paymentCompleted=true;
            this.cart.clear();
            this.cartTotal=0.0;
            return true;
        }
        return false;
    }

    public boolean logout() {
        if (this.loggedIn) {
            this.loggedIn=false;
            this.cart.clear();
            this.cartTotal=0.0;
            return true;
        }
        return false;
    }
}
