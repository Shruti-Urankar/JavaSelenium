package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginToDws {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".ico-login")).click();
		driver.findElement(By.cssSelector("#Email")).sendKeys("shruti321@gmail.com");
		driver.findElement(By.cssSelector("#Password")).sendKeys("Shrui!123");
		driver.findElement(By.cssSelector("#RememberMe")).click();
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(2000);
		driver.close();
	}
	
}


//assignment :- write script for demo wrok shop
//open browser
//maximize
//enter dws homepage
//click login link
//perform login
//close browser