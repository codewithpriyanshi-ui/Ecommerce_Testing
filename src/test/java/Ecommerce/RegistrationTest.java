package Ecommerce;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistrationTest {

    private User user;

    @BeforeClass
    public void setUp() {
        user=new User();
    }

    @BeforeMethod
    public void openBrowser() {
        System.out.println("Opening browser for Registration test...");
    }

    @Test(priority=1)
    public void testValidRegistration() {
        boolean result=user.register("Priyanshi", "priyanshi@shop.com", "pass123");
        Assert.assertTrue(result, "Valid user registration should pass");
        Assert.assertEquals(user.getName(), "Priyanshi");
    }

    @Test(priority=2)
    public void testDuplicateRegistration() {
        boolean result=user.register("Priyanshi", "priyanshi@shop.com", "pass123");
        Assert.assertFalse(result, "Duplicate email registration should fail");
    }

    @Test(priority=3)
    public void testInvalidEmailRegistration() {
        boolean result=user.register("User", "invalid-email", "pass123");
        Assert.assertFalse(result, "Invalid email registration should fail");
    }

    @AfterMethod
    public void closeBrowser() {
        System.out.println("Closing browser.\n");
    }
}
