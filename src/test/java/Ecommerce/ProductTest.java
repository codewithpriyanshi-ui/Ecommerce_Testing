package Ecommerce;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductTest {

    private User user;
    private Product product;

    @BeforeClass
    public void setUp() {
        user=new User();
        user.register("Priyanshi", "priyanshi@shop.com", "pass123");
        user.login("priyanshi@shop.com", "pass123");
        product=new Product();
    }

    @BeforeMethod
    public void openBrowser() {
        System.out.println("Opening browser for Product test...");
    }

    @Test(priority=1)
    public void testSearchExistingProduct() {
        String found=product.searchProduct("Laptop");
        Assert.assertNotNull(found, "Laptop should be found");
        Assert.assertEquals(found, "Laptop");
    }

    @Test(priority=2)
    public void testSearchUnavailableProduct() {
        String found=product.searchProduct("Refrigerator");
        Assert.assertNull(found, "Unavailable product should return null");
    }

    @Test(priority=3)
    public void testAddToCart() {
        boolean added=product.addToCart(user.isLoggedIn(), "Laptop");
        Assert.assertTrue(added, "Logged-in user should add Laptop to cart");
        Assert.assertEquals(product.getCart().size(), 1);
    }

    @AfterMethod
    public void closeBrowser() {
        System.out.println("Closing browser.\n");
    }
}
