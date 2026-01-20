package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnSearchbar {

		public static void main(String[] args) throws InterruptedException {
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://demowebshop.tricentis.com/");
			//WebElement searchFeild = driver.findElement(By.name("q"));
			//searchFeild.sendKeys("idli sambar");
			driver.findElement(By.name("q")).sendKeys("idli sambar");
			Thread.sleep(2000);
			driver.findElement(By.id("pollanswers-3")).click();
			Thread.sleep(2000);
			driver.close();
		}

	}

