package VerificationAndValidation;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyTitle  {

			public static void main(String[] args) throws Exception {
				String expected_url = "https://demowebshop.tricentis.com/";
				String expected_title = "Demo Web Shop";
				ChromeDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				Thread.sleep(2000);
				driver.get(expected_url);
				String actual_title = driver.getTitle();
				if((expected_title).equals(actual_title)) {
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
