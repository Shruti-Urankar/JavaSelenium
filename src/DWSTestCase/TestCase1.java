package DWSTestCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Assignments.BaseClass;

public class TestCase1 extends BaseClass{
	public static void main(String[] args) throws InterruptedException {
		String expected_url = "https://demowebshop.tricentis.com/";
		preCondition();
		String actual_url = driver.getCurrentUrl();
		if(actual_url.equals(expected_url)) {
			System.out.println("successfully Entered into the Demo Web Shop");
		}
		else {
			System.out.println("Incorrect URL");
		}
		login();
		Actions act = new Actions(driver);
		WebElement giftCard = driver.findElement(By.linkText("$25 Virtual Gift Card"));
		act.scrollToElement(giftCard).perform();
		act.click(giftCard).perform();
		driver.findElement(By.className("recipient-name")).sendKeys("Raju");
		driver.findElement(By.className("recipient-email")).sendKeys("raju@gmail.com");
		driver.findElement(By.className("qty-input")).clear();
		driver.findElement(By.className("qty-input")).sendKeys("2");
		driver.findElement(By.id("add-to-cart-button-2")).click();
		Thread.sleep(3000);
		driver.findElement(By.className("ico-cart")).click();
		Thread.sleep(3000);
		WebElement product = driver.findElement(By.className("product-name"));
		if (product.isDisplayed()) {
			System.out.println("Product added to the cart successfully");
		}
		else {
			System.out.println("Product not added to the cart");
		}
		logout();
		postCondition();
	}
}
