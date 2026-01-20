package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentOnXpath {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".button-2.product-box-add-to-cart-button")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Rani");
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("rani@gmail.com");
		driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("Raju");
		driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("raju@gmail.com");
		driver.findElement(By.id("giftcard_2_Message")).sendKeys("Add this gift card into my cart");
		driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
		driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
		driver.findElement(By.id("add-to-cart-button-2")).click();
		Thread.sleep(5000);
		driver.findElement(By.className("cart-label")).click();
		//driver.findElement(By.cssSelector(".header-links>ul>li:nth-child(3)>a>span")).click();
		//driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("removefromcart")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("updatecart")).click();
		Thread.sleep(2000);
		driver.close();
		
	}

}



//open the browser
//maximize the browser
//enter dws homepage
//add 25$ gift card product to the shopping cart
//fill all the details of text feilds and change the quantity into two(2)
//add the product to shopping cart
//remove the product of the shopping cart
//close the browser