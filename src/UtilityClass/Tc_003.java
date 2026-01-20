package UtilityClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Tc_003 extends BaseClass {
	 public static void main(String[] args) throws Exception {
	        preCondition();
	        Thread.sleep(2000);
	        login();
	        Thread.sleep(2000);

	        driver.findElement(By.xpath("//a[text()='14.1-inch Laptop']")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//input[@id='add-to-cart-button-31']")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//span[@class='cart-label']")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//input[@name='removefromcart']")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//input[@class='button-2 update-cart-button']")).click();
	        Thread.sleep(2000);
	        
	        List<WebElement> product = driver.findElements(By.xpath("//a[text()='14.1-inch Laptop']"));

	        if (product.size() == 0) {
	            System.out.println("14.1-inch Laptop successfully removed!");
	        } else {
	            System.out.println("14.1-inch Laptop is still present. Removal failed!");
	        }

	        logout();
	        postCondition();	
	}
}
