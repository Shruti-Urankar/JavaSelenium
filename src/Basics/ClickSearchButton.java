package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickSearchButton {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		//driver.findElement(By.id("small-searchterms")).sendKeys("Sleeping pillow");
		//driver.findElement(By.cssSelector("input[value='Search']")).click();
		
		//By using shortcut for class and id
		driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("Blanket");
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		Thread.sleep(2000);
		driver.close();
		
	}

}
