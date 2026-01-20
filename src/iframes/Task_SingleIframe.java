package iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task_SingleIframe {
	public static void main(String[] args) throws InterruptedException {
		String actual_url = "https://demo.automationtesting.in/Index.html";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.automationtesting.in/Frames.html");
		WebElement frame = driver.findElement(By.id("singleframe"));
		driver.switchTo().frame(frame);     
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Shruti Urankar");
		driver.switchTo().parentFrame();  
		driver.findElement(By.xpath("//a[text()='Home']")).click();
		String current_url = driver.getCurrentUrl();
		if(actual_url.equals(current_url)) {
			System.out.println("Successfully entered into the Homepage");
		}
		else {
			System.out.println("Not in Homepage");
		}
		driver.quit();
	}
}
