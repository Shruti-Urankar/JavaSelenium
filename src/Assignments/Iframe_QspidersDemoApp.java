//write a script for demoapp.qspiders page
//automate for deafalt, nested iframe, multiple iframe, nested with multiple iframe

package Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe_QspidersDemoApp {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Frames']")).click();
		driver.findElement(By.xpath("//section[text()='iframes']")).click();
		
		//Default iframe
		driver.findElement(By.xpath("//a[text()='Default']")).click();
		driver.switchTo().frame(0);
		driver.findElement(By.id("username")).sendKeys("Admin@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Admin@1234");
		driver.findElement(By.id("submitButton")).click();
		driver.switchTo().parentFrame();
		
		//Nested iframe
		driver.findElement(By.xpath("//a[text()='Nested iframe']")).click();
		Thread.sleep(1000);
		WebElement outerframe = driver.findElement(By.xpath("//iframe[contains(@class,'w-full')]"));
		driver.switchTo().frame(outerframe);
		Thread.sleep(1000);
		WebElement innerframe = driver.findElement(By.xpath("//div[@class='form_container']/iframe"));
		driver.switchTo().frame(innerframe);
		Thread.sleep(1000);
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Admin@1234");
		driver.findElement(By.id("confirm-password")).sendKeys("Admin@1234");
		Thread.sleep(1000);
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(1000);
		driver.switchTo().defaultContent();
		
		//Multiple iframe
		driver.findElement(By.xpath("//a[text()='Multiple iframe']")).click();
		Thread.sleep(2000);
		WebElement Signup_iframe = driver.findElement(By.xpath("//iframe[contains(@class,'w-full')]"));
		driver.switchTo().frame(Signup_iframe);
		Thread.sleep(1000);
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Admin@1234");
		driver.findElement(By.id("confirm-password")).sendKeys("Admin@1234");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Sign Up']")).click();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		
		WebElement Login_iframe = driver.findElement(By.xpath("(//iframe[contains(@class,'w-full')])[2]"));
		driver.switchTo().frame(Login_iframe);
		Thread.sleep(1000);
		driver.findElement(By.id("username")).sendKeys("Admin");
		driver.findElement(By.id("password")).sendKeys("Admin@1234");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("//a[text()='Nested with Multiple iframe']")).click();
		Thread.sleep(1000);
//		WebElement loginUrl = driver.findElement(By.xpath("//iframe[contains(@class,'w-full')]"));
//		driver.switchTo().frame(loginUrl);
		WebElement url1 = driver.findElement(By.xpath("//div[@class='form-group']/iframe"));
		driver.switchTo().frame(url1);
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
		Thread.sleep(1000);
		
	}
}
