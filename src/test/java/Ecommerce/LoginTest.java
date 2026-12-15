package Ecommerce;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {

    private User user;

    @BeforeClass
    public void setUp() {
        user=new User();
        user.register("Priyanshi", "priyanshi@shop.com", "pass123");
    }

    @BeforeMethod
    public void openBrowser() {
        System.out.println("Opening browser for Login test...");
    }

    @Test(priority=1)
    public void testInvalidLogin() {
        boolean result=user.login("priyanshi@shop.com", "wrongpass");
        Assert.assertFalse(result, "Wrong password must fail login");
        Assert.assertFalse(user.isLoggedIn());
    }

    @Test(priority=2)
    public void testValidLogin() {
        boolean result=user.login("priyanshi@shop.com", "pass123");
        Assert.assertTrue(result, "Valid credentials should pass login");
        Assert.assertTrue(user.isLoggedIn());
    }

    @AfterMethod
    public void closeBrowser() {
        System.out.println("Closing browser.\n");
    }
}
