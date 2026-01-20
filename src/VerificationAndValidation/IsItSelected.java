package VerificationAndValidation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsItSelected {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		excellent.click();
		if(excellent.isSelected()) {
			System.out.println("Excellent element is selected and Testcase is pass");
		}
		else {
			driver.close();
			throw new Exception("Excellent element is not selected and Testcase is fail");
		}
		driver.close();
		
	}

}
