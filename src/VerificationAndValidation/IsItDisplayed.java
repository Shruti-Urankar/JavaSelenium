package VerificationAndValidation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsItDisplayed {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement poll = driver.findElement(By.xpath("//strong[text()='Community poll']"));
				if(poll.isDisplayed()) {
					System.out.println("Element is displayed and testcase is pass");
	}
	else {
		driver.close();
		throw new Exception("Community poll element is not displayed and testcase failed");
	}
	driver.close();
}
}