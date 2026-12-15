package Ecommerce;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class EcommerceTest {

    private EcommerceService service;
    private User validUser;
    private User duplicateUser;
    private User invalidUser;
    private Product validProduct;
    private Product unavailableProduct;

    @BeforeClass
    public void setUpService() {
        service=new EcommerceService();

        validUser=new User("Priyanshi", "priyanshi@shop.com", "pass123");
        duplicateUser=new User("Priyanshi", "priyanshi@shop.com", "pass123");
        invalidUser=new User("User", "invalid-email", "pass123");

        validProduct=new Product("Laptop", 50000.0);
        unavailableProduct=new Product("Refrigerator", 30000.0);

        System.out.println("=== E-Commerce Service & POJO Test Data Initialized ===");
    }

    @BeforeMethod
    public void openBrowser() {
        System.out.println("Opening and refreshing browser before test...");
    }

    // ==================== 1. REGISTRATION TESTS ====================

    @Test(priority=1)
    public void testValidRegistration() {
        boolean isRegistered=service.registerUser(validUser.getName(), validUser.getEmail(), validUser.getPassword());
        Assert.assertTrue(isRegistered, "Valid user registration should succeed");
        Assert.assertEquals(service.getUserName(), validUser.getName());
        Assert.assertEquals(service.getRegisteredEmail(), validUser.getEmail());
    }

    @Test(priority=2)
    public void testDuplicateRegistration() {
        boolean isRegisteredAgain=service.registerUser(duplicateUser.getName(), duplicateUser.getEmail(), duplicateUser.getPassword());
        Assert.assertFalse(isRegisteredAgain, "Duplicate email registration should fail");
    }

    @Test(priority=3)
    public void testInvalidRegistrationEmail() {
        boolean isRegistered=service.registerUser(invalidUser.getName(), invalidUser.getEmail(), invalidUser.getPassword());
        Assert.assertFalse(isRegistered, "Registration without '@' in email should fail");
    }

    // ==================== 2. LOGIN TESTS ====================

    @Test(priority=4)
    public void testInvalidLogin() {
        boolean status=service.login(validUser.getEmail(), "wrongpass");
        Assert.assertFalse(status, "Login with wrong password must fail");
        Assert.assertFalse(service.isLoggedIn());
    }

    @Test(priority=5)
    public void testValidLogin() {
        boolean status=service.login(validUser.getEmail(), validUser.getPassword());
        Assert.assertTrue(status, "Login with valid credentials must succeed");
        Assert.assertTrue(service.isLoggedIn());
    }

    // ==================== 3. PRODUCTS TESTS ====================

    @Test(priority=6)
    public void testSearchExistingProduct() {
        String product=service.searchProduct(validProduct.getProductName());
        Assert.assertNotNull(product, "Laptop should be found in store");
        Assert.assertEquals(product, validProduct.getProductName());
    }

    @Test(priority=7)
    public void testSearchUnavailableProduct() {
        String product=service.searchProduct(unavailableProduct.getProductName());
        Assert.assertNull(product, "Unavailable product should return null");
    }

    @Test(priority=8)
    public void testAddProductToCart() {
        boolean added=service.addToCart(validProduct.getProductName());
        Assert.assertTrue(added, "Logged-in user should be able to add Laptop to cart");
        Assert.assertEquals(service.getCart().size(), 1);
    }

    // ==================== 4. LOGOUT TESTS ====================

    @Test(priority=9)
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
