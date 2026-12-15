package Ecommerce;

public class User {

    private String name;
    private String email;
    private String password;
    private String registeredEmail;
    private String registeredPassword;
    private boolean loggedIn;

    public User() {
        this.loggedIn=false;
    }

    public User(String name, String email, String password) {
        this.name=name;
        this.email=email;
        this.password=password;
        this.loggedIn=false;
    }

    // Getters & Setters
    public String getName() { return name; }
    public void setName(String name) { this.name=name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email=email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password=password; }

    public boolean isLoggedIn() { return loggedIn; }

    // 1. REGISTRATION
    public boolean register(String name, String email, String password) {
        if (name == null || name.isEmpty() || email == null || !email.contains("@") || password == null || password.length() < 4) {
            return false;
        }
        if (email.equalsIgnoreCase(this.registeredEmail)) {
            return false;
        }
        this.name=name;
        this.registeredEmail=email;
        this.registeredPassword=password;
        return true;
    }

    // 2. LOGIN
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

    // 3. LOGOUT
    public boolean logout() {
        if (this.loggedIn) {
            this.loggedIn=false;
            return true;
        }
        return false;
    }
}
