//write a script for naukri page
//open the browser
//maximize the browser
//enter into naukri page
//click register link
//fill all the details of register form
//while filling choose experience section and upload your resume
//click register now
//after clicking close the browser

package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NaukriRegistration {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/");
		driver.findElement(By.xpath("//a[@id='register_Layer']")).click();
		driver.findElement(By.id("name")).sendKeys("Shruti Urankar");
		driver.findElement(By.id("email")).sendKeys("shruti@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Shruti!123");
		driver.findElement(By.id("mobile")).sendKeys("9876543210");
		driver.findElement(By.xpath("//h2[contains(text(),'experienced')]")).click();
		WebElement fileUpload = driver.findElement(By.xpath(""));
		fileUpload.sendKeys("");
		driver.findElement(By.cssSelector(".ico.resman-icon.resman-icon-check-box")).click();
	}
}
