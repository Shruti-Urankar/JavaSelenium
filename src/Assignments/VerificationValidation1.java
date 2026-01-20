package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerificationValidation1 {
	public static void main(String[] args) throws Exception {
	String expected_url = "https://demowebshop.tricentis.com/";
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	Thread.sleep(2000);
	driver.get(expected_url);
	String actual_url = driver.getCurrentUrl();
	if((expected_url).equals(actual_url)) {
		System.out.println("I'm in targeted webpage");
		System.out.println("Test case is pass");
	}
	else {
		System.out.println("I'm not in targeted webpage");
	    driver.close();
	    throw new Exception ("Testcase is fail");	
	}
	driver.findElement(By.xpath("//a[@class='ico-login']")).click();
	driver.findElement(By.xpath("//input[@class='email']")).sendKeys("shruti321@gmail.com");
	driver.findElement(By.xpath("//input[@class='password']")).sendKeys("Shrui!123");
	driver.findElement(By.xpath("//input[@name='RememberMe']")).click();
	driver.findElement(By.xpath("//input[@value='Log in']")).click();
	//driver.findElement(By.xpath("//h2[@class='product-title']/a[contains(text(),'$25 Virtual Gift')]")).click();
	driver.findElement(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//input[@class='recipient-name']")).sendKeys("Rani");
	driver.findElement(By.xpath("//input[@class='recipient-email']")).sendKeys("rani@gmail.com");
//	driver.findElement(By.xpath("//input[@class='sender-name']")).sendKeys("Shruti");
//	driver.findElement(By.xpath("//input[@class='sender-email']")).sendKeys("shruti321@gmail.com");
	driver.findElement(By.xpath("//textarea[@class='message']")).sendKeys("I want to add this gift cart into my shopping cart");
	driver.findElement(By.xpath("//input[@id='add-to-cart-button-2']")).click();
	Thread.sleep(4000);
	driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
	WebElement product = driver.findElement(By.xpath("//a[@class='product-name']"));
	if (product.isDisplayed()) {
		System.out.println("Product added to the cart");
	}
	else {
		System.out.println("Product not added to the cart");
	}
	driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
	Thread.sleep(2000);
	driver.close();
	}

}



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
