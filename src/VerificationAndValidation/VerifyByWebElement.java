package VerificationAndValidation;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByWebElement {
	public static void main(String[] args) throws InterruptedException {
		String expected_url = "https://demowebshop.tricentis.com/";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get(expected_url);
		try {
			driver.findElement(By.xpath("//h2[contains(text(),'Welcome to our store']"));
			System.out.println("TestCase is Pass");
		} catch (Exception e) {
			System.out.println("TestCase is Fail");
		}
		Thread.sleep(2000);
		driver.close();
		
	}

}


//Assignment
//Open the browser
//maximize
//Enter into demo web shop homepage
//verify the page by using url
//do login
//click or add 25$ mutual gift card to the shopping cart
//fill all the details of mutual gift card
//add the product to shopping cart
//check whether the product is successfully added inside your shopping cart page or not
//do logout
//close browser


//open browser
//maximize
//enter into dws 
//verify the page by using title
//do login
//after verification add build your own cheap computer to the shopping cart
//configure with low configuration
//quantity should be 3
//add product to the shopping cart
//remove the product from shopping cart
//verify whether the product is successfully removed from shopping cart page or not
//do logout
//close the browser

