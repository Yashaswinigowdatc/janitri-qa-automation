package assignment;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Opencart1 {
	public static void main(String[] args)throws InterruptedException  {
		ChromeDriver driver =new ChromeDriver();
        driver.get("https://awesomeqa.com/ui/");
        driver.manage().window().maximize();
        //my account
        driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/a/i")).click();
        Thread.sleep(10000);
  //login
   driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a")).click();
   Thread.sleep(5000);
   //
   driver.findElement(By.id("input-email")).sendKeys("yashaswinigowda57@gmail.com");
   
   driver.findElement(By.id("input-password")).sendKeys("yashu1234");
   //login
   driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input")).click();
   Thread.sleep(5000);
   //desktop
   driver.findElement(By.xpath("//*[@id=\"menu\"]/div[2]/ul/li[1]/a")).click();
   Thread.sleep(5000);
   //all options
   driver.findElement(By.xpath("//*[@id=\"menu\"]/div[2]/ul/li[1]/div/a")).click();
  Thread.sleep(5000);
   //click on item
   driver.findElement(By.xpath("//*[@id=\"content\"]/div[4]/div[3]/div/div[1]/a/img")).click();
   Thread.sleep(5000);
   //quantity
   driver.findElement(By.xpath("//*[@id=\"input-quantity\"]")).click();
   Thread.sleep(5000);
   //add to cart
   driver.findElement(By.xpath(" //*[@id=\"button-cart\"]")).click();
   Thread.sleep(5000);
//items 
   driver.findElement(By.xpath("//*[@id=\"cart\"]/button")).click();
   Thread.sleep(5000);
   
   //view cart
   driver.findElement(By.xpath("//*[@id=\"cart\"]/ul/li[2]/div/p/a[1]/strong/i")).click();
   Thread.sleep(5000);
   
   
   //tax
   driver.findElement(By.xpath("//*[@id=\"accordion\"]/div[2]/div[1]/h4/a")).click();
   Thread.sleep(5000);
   
   //
   WebElement listbox=driver.findElement(By.id("input-country"));
	 Select select=new Select(listbox);
    Thread.sleep(5000);
    select.selectByIndex(123);
    
    WebElement listbox1=driver.findElement(By.id("input-zone"));
	 Select select1=new Select(listbox);
   Thread.sleep(5000);
   select.selectByIndex(50);
   
   
   driver.findElement(By.id("input-postcode")).sendKeys("562101");
   
   driver.findElement(By.xpath("//*[@id=\"content\"]/div[3]/div[2]/a")).click();
   Thread.sleep(5000);
   

  


driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/a/span[1]")).click();
Thread.sleep(5000);

driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/ul/li[5]/a")).click();
Thread.sleep(5000);
driver.findElement(By.xpath("//*[@id=\"content\"]/div/div/a")).click();
Thread.sleep(5000);


	}
}
