package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssTraversing {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".poll-options>li>input")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".poll-options>li:nth-child(2)>input")).click();	
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".poll-options>li:nth-child(3)>input")).click();	
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".poll-options>li:nth-child(4)>input")).click();
		Thread.sleep(2000);
		driver.close();
	}
}


//open browser
//maximize
//enter dws homepage
//click excellent
//click good
//poor
//very bad radio buttons by using css traversing
//close browser
