package assignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class BaseTest {
    public WebDriver driver;

    @BeforeMethod
    public void setUp() throws InterruptedException {
        try {
            System.out.println(">>> Setting up ChromeDriver");

            // Replace path below with your actual file path
            System.setProperty("webdriver.chrome.driver", "C:\\Drivers\\chromedriver.exe");

            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://dev-dash.janitri.in");
            Thread.sleep(5000);

            System.out.println(">>> Browser launched successfully");

        } catch (Exception e) {
            System.out.println(">>> ERROR in setup: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}