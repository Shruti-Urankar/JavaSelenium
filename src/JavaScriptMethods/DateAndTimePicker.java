package JavaScriptMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DateAndTimePicker {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Date & Time Picker']")).click();
		driver.findElement(By.xpath("//section[text()='Date Picker']")).click();
		
		//Simple Date Picker
		driver.findElement(By.linkText("Simple Date Picker")).click();
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement date = driver.findElement(By.xpath("//input[//input[@type='text']]"));
		js.executeScript("arguments[0].value='25/12/2025';", date);
		
		
		//DropDown Date Picker
		driver.findElement(By.linkText("Dropdown DatePicker")).click();
		Thread.sleep(1000);
		WebElement dropdown = driver.findElement(By.xpath("//input[//input[@type='text']]"));
		js.executeScript("arguments[0].value='25/12/2025';", dropdown);
		
		//Icon Trigger
		driver.findElement(By.linkText("Icon Trigger")).click();
		Thread.sleep(1000);
		WebElement icontrigger = driver.findElement(By.xpath("//input[contains(@class,'bg-slate-100')]"));
		js.executeScript("arguments[0].value='27/12/2025';", icontrigger);
		
		//Time Picker
		driver.findElement(By.linkText("Time Picker")).click();
		driver.findElement(By.linkText("Default")).click();
		Thread.sleep(1000);
		WebElement time = driver.findElement(By.xpath("//input[//input[@type='text']]"));
		js.executeScript("arguments[0].value='10:30 AM';", time);
		
		//Time Picker Clock
		driver.findElement(By.linkText("Time Picker Clock")).click();
		Thread.sleep(1000);
		WebElement timepicker = driver.findElement(By.xpath("//input[//input[@type='text']]"));
		js.executeScript("arguments[0].value='10:40 AM';", timepicker);
		
	}
}
