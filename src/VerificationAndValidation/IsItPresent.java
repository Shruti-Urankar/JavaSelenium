package VerificationAndValidation;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsItPresent {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		try {
//			driver.findElement(By.className("register"));
			driver.findElement(By.className("ico-register"));
			System.out.println("Element is present");
		} catch (Exception e) {
			driver.close();
			throw new Exception("Testcase is failed because register element is not present");
		}
		driver.close();
	}
}

