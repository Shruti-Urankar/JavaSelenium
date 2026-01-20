package iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleIframe {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.automationtesting.in/Frames.html");
		//driver.switchTo().frame(1);     //index of the frame
		//driver.switchTo().frame("singleframe");         //id value or name value of the frame
		WebElement frame = driver.findElement(By.id("singleframe"));
		driver.switchTo().frame(frame);     //WebElement of the frame
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Dont come late");		
	}
}
