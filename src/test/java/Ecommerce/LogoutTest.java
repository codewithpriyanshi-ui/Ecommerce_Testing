package Ecommerce;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LogoutTest {

    private User user;

    @BeforeClass
    public void setUp() {
        user=new User();
        user.register("Priyanshi", "priyanshi@shop.com", "pass123");
        user.login("priyanshi@shop.com", "pass123");
    }

    @BeforeMethod
    public void openBrowser() {
        System.out.println("Opening browser for Logout test...");
    }

    @Test(priority=1)
    public void testValidLogout() {
        boolean loggedOut=user.logout();
        Assert.assertTrue(loggedOut, "Logged-in user should log out successfully");
        Assert.assertFalse(user.isLoggedIn());
    }

    @AfterMethod
    public void closeBrowser() {
        System.out.println("Closing browser.\n");
    }
}
