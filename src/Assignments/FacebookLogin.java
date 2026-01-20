package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("a[data-testid='open-registration-form-button']")).click();
		driver.findElement(By.cssSelector("input[name='firstname']")).sendKeys("Shruti");
		driver.findElement(By.cssSelector("input[name='lastname']")).sendKeys("Urankar");
		driver.findElement(By.cssSelector("#day")).sendKeys("25");
		driver.findElement(By.cssSelector("#month")).sendKeys("Jan");
		driver.findElement(By.cssSelector("#year")).sendKeys("2003");
		driver.findElement(By.className("_58mt")).click();
		driver.findElement(By.cssSelector("input[name='reg_email__']")).sendKeys("shruti25@gmail.com");
		driver.findElement(By.cssSelector("#password_step_input")).sendKeys("Shruti@123");
		Thread.sleep(2000);
		driver.close();
		
	}

}
