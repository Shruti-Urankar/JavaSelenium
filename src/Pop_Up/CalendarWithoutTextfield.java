package Pop_Up;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CalendarWithoutTextfield {
	public static void main(String[] args) throws InterruptedException {
		LocalDate date = LocalDate.now();
		//Date Formatter
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		//Today Date
		String todayDate = date.format(formatter);
		System.out.println(todayDate);
		//Date after 120 days
		LocalDate plus = date.plusDays(200);
		String plusDate = plus.format(formatter);
		System.out.println(plusDate);
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(2000);
		driver.findElement(By.id("dvfarecal")).click();
		Thread.sleep(1000);
		//driver.findElement(By.id("trd_0_14/12/2025")).click();
		driver.findElement(By.xpath("//li[contains(@id,'"+todayDate+"')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("divRtnCal")).click();
		Thread.sleep(1000);
//		driver.findElement(By.id("img2Nex")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.id("img2Nex")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.id("img2Nex")).click();
//		Thread.sleep(1000);
		while (true) {
		    if (driver.findElements(By.xpath("//li[contains(@id,'" + plusDate + "')]")).size() > 0) {
		        driver.findElement(By.xpath("//li[contains(@id,'" + plusDate + "')]")).click();
		        break;  
		    } else {
		        driver.findElement(By.id("img2Nex")).click();
		        Thread.sleep(800);
		    }
		}
		//driver.findElement(By.xpath("//li[@id='snd_6_11/04/2026']")).click();
		//driver.findElement(By.xpath("//li[contains(@id,'"+plusDate+"')]")).click();
		Thread.sleep(1000);
		driver.close();
	}
}
