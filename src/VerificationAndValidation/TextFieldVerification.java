package VerificationAndValidation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextFieldVerification {
	public static void main(String[] args) throws Exception {
		String expected_data = "Hoddie";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement searchFeild = driver.findElement(By.xpath("//input[@name='q']"));
		searchFeild.sendKeys(expected_data);
		String actual_data= searchFeild.getAttribute("value");
		System.out.println("SearchFeild data is: "+ actual_data);
		if(expected_data.equals(actual_data)){
			System.out.println("Data is same and Testcase pass");
		}
		else {
			driver.close();
			throw new Exception("Data is not same and Testcase fail");
		}
		Thread.sleep(2000);
		driver.close();
	}

}
