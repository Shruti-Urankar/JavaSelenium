package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerificationValidation2 {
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
		driver.findElement(By.xpath("//a[contains(text(),'Computers')]")).click();
		driver.findElement(By.xpath("//a[contains(text(),' Desktops')]")).click();
		driver.findElement(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='product_attribute_72_5_18_52']")).click();
		driver.findElement(By.xpath("//input[@id='product_attribute_72_6_19_54']")).click();
		driver.findElement(By.xpath("//input[@id='product_attribute_72_3_20_57']")).click();
		driver.findElement(By.xpath("//input[@id='product_attribute_72_8_30_93']")).click();
		driver.findElement(By.xpath("//input[@id='addtocart_72_EnteredQuantity']")).clear();
		driver.findElement(By.xpath("//input[@id='addtocart_72_EnteredQuantity']")).sendKeys("3");
		driver.findElement(By.xpath("//input[@id='add-to-cart-button-72']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
		driver.findElement(By.xpath("//input[@name='removefromcart']")).click();
		WebElement remove = driver.findElement(By.xpath("//input[@name='updatecart']"));
		if (remove.isDisplayed()) {
			System.out.println("Product removed");		
		} else {
			System.out.println("Product not removed");
		}
		driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
		Thread.sleep(2000);
		driver.close();
	}

}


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