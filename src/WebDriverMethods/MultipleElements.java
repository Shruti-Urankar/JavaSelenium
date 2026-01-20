package WebDriverMethods;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElements {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		//First way of find Multiple Elements with common attribute
		List<WebElement> poll = driver.findElements(By.xpath("//input[@name='pollanswers-1']"));
		for(WebElement web : poll) {
			web.click();
			Thread.sleep(1000);
		}
		//Second way of find Multiple Elements by traversing from common parent to child elements
		List<WebElement> nav = driver.findElements(By.xpath("//div[@class='header-links']/ul/li/a"));
		for(WebElement web : nav) {
			web.click();
			Thread.sleep(1000);
			driver.navigate().back();
		}
		Thread.sleep(2000);
		driver.close();
	}

}
