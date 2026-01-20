package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnWebElements {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		WebElement register = driver.findElement(By.className("ico-register"));
		register.click();
		Thread.sleep(2000);
		
		WebElement login = driver.findElement(By.className("ico-login"));
		login.click();
		Thread.sleep(2000);
		
		WebElement shoppingCart = driver.findElement(By.className("ico-cart"));
		shoppingCart.click();
		Thread.sleep(2000);
		
		WebElement wishlist = driver.findElement(By.className("ico-wishlist"));
		wishlist.click();
		Thread.sleep(2000);
		driver.close();
	}
}
