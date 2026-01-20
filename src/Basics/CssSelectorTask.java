package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorTask {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".ico-register")).click();
		driver.findElement(By.cssSelector("#gender-female")).click();
		driver.findElement(By.cssSelector("#FirstName")).sendKeys("Shruti");
		driver.findElement(By.cssSelector("#LastName")).sendKeys("Urankar");
		driver.findElement(By.cssSelector("#Email")).sendKeys("shruti321@gmail.com");
		driver.findElement(By.cssSelector("#Password")).sendKeys("Shrui!123");
		driver.findElement(By.cssSelector("#ConfirmPassword")).sendKeys("Shrui!123");
		driver.findElement(By.cssSelector("#register-button")).click();
		Thread.sleep(2000);
		driver.close();
		
	}

}


//open browser
//maximize the browser
//enter dws webpage
//click on register link 
//fill all the details of register form 
//click the register button
//close the browser