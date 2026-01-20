package Pop_Up;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessMode {
	public static void main(String[] args) throws InterruptedException {
		String registered_url = "https://demowebshop.tricentis.com/register";
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-register")).click();
		Thread.sleep(2000);
		String actual_url = driver.getCurrentUrl();
		if(registered_url.equals(actual_url)) {
			System.out.println("Successfully Entered into Register Page and TestCase Pass");
	}
		else {
			System.out.println("Enter into Register Page is Unsuccessfull and TestCase Fail");
		}
		driver.close();
	}
}
