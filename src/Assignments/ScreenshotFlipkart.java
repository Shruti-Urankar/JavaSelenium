//Write a script for flipkart app
//open the browser 
//maximize
//enter into flipkart
//Click login link
//take the screenshot of the login module
//close the browser

package Assignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotFlipkart {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//span[text()='Login']")).click();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Selenium_Practical\\com.crm.SeleniumA13\\src\\TakeScreenshot\\FlipkartLoginPage.png");
		FileHandler.copy(from, to);
		Thread.sleep(3000);
		driver.quit();
	}
}