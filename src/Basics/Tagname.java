package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tagname {
	public static void main(String[] args) throws InterruptedException {
		//open the web browser
		ChromeDriver driver = new ChromeDriver();
		//Maximize the browser
		driver.manage().window().maximize();
		//waiting condition
		Thread.sleep(2000);
		//Enter into dws page
		driver.get("https://demowebshop.tricentis.com/");
		WebElement searchFeild = driver.findElement(By.tagName("input"));
		searchFeild.sendKeys("idli sambar");
		//close the browser
		Thread.sleep(3000);
		driver.close();
	}

}
