package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheepComputer {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Computers')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),' Desktops')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='65']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='91']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='58']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type='checkbox'])[3]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@class='qty-input']")).clear();
		driver.findElement(By.xpath("//input[@class='qty-input']")).sendKeys("2");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@data-productid='72']")).click();
		Thread.sleep(5000);	
		driver.findElement(By.xpath("//span[@class='cart-label']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@value='checkout']")).click();
		Thread.sleep(2000);
		driver.close();
	}
}


//Open the browser 
//Maximize the browser 
//Enter into dws home page
//add build your own chip computers 
//Select high confrigration figure 
//Quantity is 2 
//Add the product to the shopping cart 
//Click on i agree
//Click on checkout 
//Close the browser
