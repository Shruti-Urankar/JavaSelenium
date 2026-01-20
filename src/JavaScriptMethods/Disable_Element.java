package JavaScriptMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Disable_Element {
	public static void main(String[] args) throws InterruptedException {
		String oracleSignUpPage = "https://www.oracle.com/java/technologies/downloads/";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.oracle.com/java/technologies/downloads/");
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement jdk = driver.findElement(By.linkText("jdk-17.0.17_linux-x64_bin.rpm"));
		js.executeScript("arguments[0].click;",jdk);
		jdk.click();
		WebElement disable_Element = driver.findElement(By.linkText("Download jdk-17.0.17_linux-x64_bin.rpm"));
		js.executeScript("arguments[0].click;",disable_Element);
		Thread.sleep(2000);
		if(driver.getCurrentUrl().equals(oracleSignUpPage)) {
			System.out.println("I have successfully click the disable element");
		}
		else {
			System.out.println("Clickimng on disable element is unsuccessfull");
		}
		Thread.sleep(2000);
		driver.quit();
		

	}
}
