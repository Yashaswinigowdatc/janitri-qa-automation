package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Opencart {


public static void main(String[] args) throws InterruptedException {

		
		 ChromeDriver driver =new ChromeDriver();
         driver.get("https://awesomeqa.com/ui/");
         driver.manage().window().maximize();
     driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/a/span[1]")).click();
   Thread.sleep(5000);
    driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/ul/li[1]/a")).click();
    Thread.sleep(5000);
    
    
    driver.findElement(By.id("input-firstname")).sendKeys("Yashaswini");
     driver.findElement(By.id("input-lastname")).sendKeys("Gowda");
     
  driver.findElement(By.id("input-email")).sendKeys("yashaswinigowda57@gmail.com");
  driver.findElement(By.id("input-telephone")).sendKeys("9964711240");
   driver.findElement(By.id("input-password")).sendKeys("yashu1234");
  driver.findElement(By.id("input-confirm")).sendKeys("yashu1234");
   WebElement radio1 = driver.findElement(By.xpath("//*[@id=\"content\"]/form/fieldset[3]/div/div/label[2]/input"));	
radio1.click();
WebElement radio = driver.findElement(By.xpath("//*[@id=\"content\"]/form/div/div/input[1]"));	
radio.click();
driver.findElement(By.xpath("//*[@id=\"content\"]/form/div/div/input[2]")).click();
driver.findElement(By.xpath("//*[@id=\"content\"]/div/div/a")).click();

	}
	}

