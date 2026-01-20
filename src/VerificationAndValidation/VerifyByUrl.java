package VerificationAndValidation;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByUrl {
	public static void main(String[] args) throws Exception {
		String expected_url = "https://demowebshop.tricentis.com/";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get(expected_url);
		String actual_url = driver.getCurrentUrl();
		if((expected_url).equals(actual_url)) {
			System.out.println("I'm in targeted webpage");
			driver.findElement(By.xpath("//a[@class='ico-register']")).click();
			System.out.println("Test case is pass");
		}
		else {

			System.out.println("I'm not in targeted webpage");
		    driver.close();
		    throw new Exception ("Testcase is fail");	
		}
		Thread.sleep(3000);
		driver.close();

	}
}