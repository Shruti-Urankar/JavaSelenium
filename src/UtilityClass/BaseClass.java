package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	public static ChromeDriver driver=null;
	public static void preCondition() throws InterruptedException {
		//open the browser
		driver = new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//waiting condition
		Thread.sleep(2000);
		//enter into dws page
		driver.get("https://demowebshop.tricentis.com/");
	}
	
	public static void login() {
		driver.findElement(By.className("ico-login")).click();	
		driver.findElement(By.id("Email")).sendKeys("shruti321@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Shrui!123");
		driver.findElement(By.cssSelector("#RememberMe")).click();
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	
	public static void logout() {
		driver.findElement(By.xpath("//a[text()='Log out']")).click();
	}
	
	public static void postCondition() {
		driver.quit();
	}
}
