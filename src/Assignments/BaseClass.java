package Assignments;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass {
	public static WebDriver driver=null;
	public static void preCondition() throws InterruptedException {
		
	        String browser="CHROME";             // here change chrome,firefox,edge.
			if(browser.equalsIgnoreCase("chrome")) {
				driver=new ChromeDriver();
			}
			else if (browser.equalsIgnoreCase("edge")) {
				driver=new EdgeDriver();
			}
			else if (browser.equalsIgnoreCase("firefox")) {
				driver=new FirefoxDriver();
			}
			else {
				driver=new ChromeDriver();
			}
			
		//maximize the browser
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		//enter into dws page
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		}
	
	public static void login() {
		driver.findElement(By.className("ico-login")).click();	
		driver.findElement(By.id("Email")).sendKeys("shruti321@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Shrui!123");
		driver.findElement(By.cssSelector("#RememberMe")).click();
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	
	public static void logout() {
		driver.findElement(By.xpath("//a[text()='Log out']")).click();	
	}
	
	public static void postCondition() {
		driver.quit();
	}
}
