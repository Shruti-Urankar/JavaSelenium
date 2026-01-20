package VerificationAndValidation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsItEnabled {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement login = driver.findElement(By.className("ico-login"));
		if (login.isEnabled()) {
			System.out.println("Login Element is Enabled and Testcase is pass");
			login.click();			
		}
		else {
			driver.close();
			throw new Exception("Login Element is not Enabled and Testcase is fail");
		}
		driver.close();
	}

}