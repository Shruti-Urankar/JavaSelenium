	package ScreenShot;

	import java.io.File;
	import java.io.IOException;
	import java.time.Duration;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.io.FileHandler;

	public class WholePage {
		public static void main(String[] args) throws IOException, InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://demowebshop.tricentis.com/");
			TakesScreenshot ts = (TakesScreenshot) driver;
			File from = ts.getScreenshotAs(OutputType.FILE);
			File to = new File("C:\\Selenium_Practical\\com.crm.SeleniumA13\\src\\TakeScreenshot\\dwsHome.png");
			FileHandler.copy(from, to);
			Thread.sleep(3000);
			driver.quit();
		}
	}

	


	//Assignment 3
	//Write a script for amazon page
	//open the browser 
	//maximize
	//enter into amazon page
	//Search for bike
	//inside the searchfield
	//take the screenshot of the bike page
	//close the browser

	//Assignment 4
	//Open the browser
	//maximize
	//enter into amazon page
	//search for winter clothes
	//winter clothes for women
	//fetch the name of the all the product and display it in console
	//close the browser
