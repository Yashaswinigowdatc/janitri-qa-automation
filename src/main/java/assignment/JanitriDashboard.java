package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class JanitriDashboard {

	public static void main(String[] args)throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://dashboard.janitri.in/");
		  driver.manage().window().maximize();
		  driver.findElement(By.id("formEmail")).sendKeys("yashaswinigowda57@gmail.com");
	        Thread.sleep(1000);
	        driver.findElement(By.id("formPassword")).sendKeys("password123");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//*[@id=\"__next\"]/div/div/div/div/form/div/img")).click();
	        Thread.sleep(3000);
	        driver.findElement(By.xpath("//*[@id=\"__next\"]/div/div/div/div/form/button/span[1]")).click();
	        Thread.sleep(3000);
	        
	}

}
