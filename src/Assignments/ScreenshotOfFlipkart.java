//Assignment 2
//open the browser 
//maximize
//enter into flipkart
//Do mouse hovering to the fashion section
//after mouse hovering take the screenshot

package Assignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotOfFlipkart {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		Actions act = new Actions(driver);
		WebElement fashion = driver.findElement(By.xpath("//span[text()='Fashion']"));
		act.moveToElement(fashion).perform();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Selenium_Practical\\com.crm.SeleniumA13\\src\\TakeScreenshot\\FlipkartFashion.png");
		FileHandler.copy(from, to);
		Thread.sleep(3000);
		driver.quit();
	}
}
