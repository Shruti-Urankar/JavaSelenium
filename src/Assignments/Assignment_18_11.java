//write script for dws homepage
//open the browser
//maximize the browser
//enter demo web shop(dws)
//click gift card product page
//add all products to the shopping cart
//close the browser

package Assignments;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_18_11 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
		List<WebElement> giftCards = driver.findElements(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']"));
		for(WebElement web : giftCards) {
			web.click();
			Thread.sleep(2000);
			
    			driver.findElement(By.xpath("//input[@class='recipient-name']")).sendKeys("Raju");
	            driver.findElement(By.xpath("//input[@class='recipient-email']")).sendKeys("raju@gmail.com");
	            driver.findElement(By.xpath("//input[@class='sender-name']")).sendKeys("Rani");
	            driver.findElement(By.xpath("//input[@class='sender-email']")).sendKeys("rani@gmail.com");
	            driver.findElement(By.xpath("//textarea[@class='message']")).sendKeys("Sending this Gift Card to you!!");
	            Thread.sleep(2000);
	            driver.findElement(By.xpath("//input[@class='button-1 add-to-cart-button']")).click();
	            Thread.sleep(2000);
	            driver.navigate().back();
	            Thread.sleep(2000);

		}
		Thread.sleep(2000);
		driver.close();
	}

}


