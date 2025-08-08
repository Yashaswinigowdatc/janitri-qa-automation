package assignment;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest
{
     @Test
     public void testLoginWithEmptyFieldsShowsError() throws InterruptedException {
    System.out.println(">>> Starting empty field login test");

    // Click login button directly without entering email/password
    WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
    loginBtn.click();

    // Add wait if needed for error to appear
    Thread.sleep(2000); // Use WebDriverWait if you can

    // Find error message (update text as per actual site)
    WebElement error = driver.findElement(By.xpath("//*[contains(text(),'required') or contains(text(),'Error')]"));

    // Assert error is visible
    Assert.assertTrue(error.isDisplayed(), "Error message not shown for empty fields");

    System.out.println(">>> Test passed: Error message shown for empty fields");
}

    @Test
    public void testInvalidLoginShowErrorMsg() {
        LoginPage login = new LoginPage(driver);
        login.enterEmail("user1@gmail.com");
        login.enterPassword("user1234");
        login.clickLogin();

        // To do: locate and assert error message
    }

    @Test
    public void testPasswordMaskedbutton() {
        // To do: test eye icon if it exists
}
}
