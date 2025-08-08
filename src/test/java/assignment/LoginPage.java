package assignment;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class LoginPage {

		    WebDriver driver;

		    // Constructor
		    public LoginPage(WebDriver driver) {
		        this.driver = driver;
		    }

		    // Locators
		    By email = By.id("formEmail");
		    By password = By.id("formPassword");
		    By loginButton = By.xpath("//*[@id=\"root\"]/div/div/div[2]/div/div/form/button");

		    // Actions
		    public void enterEmail(String mail) {
		        driver.findElement(email).sendKeys(mail);
		    }

		    public void enterPassword(String pass) {
		        driver.findElement(password).sendKeys(pass);
		    }

		    public void clickLogin() {
		        driver.findElement(loginButton).click();
		    }

		    public boolean isLoginButtonEnabled() {
		        return driver.findElement(By.xpath("//button[contains(.,'Login')]")).isEnabled();
		    }
		
	

}
