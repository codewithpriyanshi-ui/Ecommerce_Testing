package Ecommerce;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class EcommerceTest {

    private EcommerceService service;

    @BeforeClass
    public void setUpService() {
        service=new EcommerceService();
        System.out.println("=== E-Commerce Service Initialized ===");
    }

    @BeforeMethod
    public void openBrowser() {
        System.out.println("Opening and refreshing browser before test...");
    }

    // ==================== 1. REGISTRATION TESTS ====================

    @Test(priority=1)
    public void testValidRegistration() {
        boolean isRegistered=service.registerUser("Priyanshi", "priyanshi@shop.com", "pass123");
        Assert.assertTrue(isRegistered, "Valid user registration should succeed");
        Assert.assertEquals(service.getUserName(), "Priyanshi");
        Assert.assertEquals(service.getRegisteredEmail(), "priyanshi@shop.com");
    }

    @Test(priority=2)
    public void testDuplicateRegistration() {
        boolean isRegisteredAgain=service.registerUser("Priyanshi", "priyanshi@shop.com", "pass123");
        Assert.assertFalse(isRegisteredAgain, "Duplicate email registration should fail");
    }

    @Test(priority=3)
    public void testInvalidRegistrationEmail() {
        boolean isRegistered=service.registerUser("User", "invalid-email", "pass123");
        Assert.assertFalse(isRegistered, "Registration without '@' in email should fail");
    }

    // ==================== 2. LOGIN TESTS ====================

    @Test(priority=4)
    public void testInvalidLogin() {
        boolean status=service.login("priyanshi@shop.com", "wrongpass");
        Assert.assertFalse(status, "Login with wrong password must fail");
        Assert.assertFalse(service.isLoggedIn());
    }

    @Test(priority=5)
    public void testValidLogin() {
        boolean status=service.login("priyanshi@shop.com", "pass123");
        Assert.assertTrue(status, "Login with valid credentials must succeed");
        Assert.assertTrue(service.isLoggedIn());
    }

    // ==================== 3. PRODUCTS TESTS ====================

    @Test(priority=6)
    public void testSearchExistingProduct() {
        String product=service.searchProduct("Laptop");
        Assert.assertNotNull(product, "Laptop should be found in store");
        Assert.assertEquals(product, "Laptop");
    }

    @Test(priority=7)
    public void testSearchUnavailableProduct() {
        String product=service.searchProduct("Refrigerator");
        Assert.assertNull(product, "Unavailable product should return null");
    }

    @Test(priority=8)
    public void testAddProductToCart() {
        boolean added=service.addToCart("Laptop");
        Assert.assertTrue(added, "Logged-in user should be able to add Laptop to cart");
        Assert.assertEquals(service.getCart().size(), 1);
    }

    // ==================== 4. PAYMENT TESTS ====================

    @Test(priority=9)
    public void testInvalidPaymentAmount() {
        boolean paid=service.processPayment("UPI", 1000.0); // Less than 50000.0
        Assert.assertFalse(paid, "Payment should fail if amount is less than cart total");
        Assert.assertFalse(service.isPaymentCompleted());
    }

    @Test(priority=10)
    public void testValidPayment() {
        boolean paid=service.processPayment("UPI", 50000.0);
        Assert.assertTrue(paid, "Payment should succeed with valid method and full amount");
        Assert.assertTrue(service.isPaymentCompleted());
        Assert.assertEquals(service.getCart().size(), 0, "Cart should be empty after payment");
    }

    // ==================== 5. LOGOUT TESTS ====================

    @Test(priority=11)
    public void testValidLogout() {
        boolean loggedOut=service.logout();
        Assert.assertTrue(loggedOut, "Logged-in user should log out successfully");
        Assert.assertFalse(service.isLoggedIn(), "User status should be logged out");
    }

    @AfterMethod
    public void closeBrowser() {
        System.out.println("Closing browser after test.\n");
    }

    @AfterClass
    public void tearDownService() {
        System.out.println("=== E-Commerce Service Closed ===");
    }
}
