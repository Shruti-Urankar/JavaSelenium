//Open
//Maximize 
//Enter
//Login
//Click books products 
//Add all the products 
//After adding all the products, find which having highest price, then remove that product which is having highest price 
//After removing verify weather that highest price product successfully remove from the shopping cart 
//Logout 
//Close

package Assignments;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import UtilityClass.BaseClass;

public class Task_20_12_3 extends BaseClass {
	public static void main(String[] args) throws InterruptedException {
		String cart="https://demowebshop.tricentis.com/cart";
		preCondition();
		login();
		driver.findElement(By.xpath("//a[contains(text(),'Books')]")).click();

		List<WebElement> addtocart=driver.findElements(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']"));
		for (WebElement web : addtocart) {
			web.click();
			Thread.sleep(2000);
		}
	
		Thread.sleep(2000);
		driver.findElement(By.linkText("Shopping cart")).click();
		Thread.sleep(2000);
	
		List<WebElement> removefromcart = driver.findElements(By.xpath("//input[@name='removefromcart']"));

		List<WebElement> price = driver.findElements(By.xpath("//span[@class='product-unit-price']"));

		double highestprice=0;
		int index=0;
		
		for(int i=0;i<price.size();i++) {
				String priceText=price.get(i).getText();
				double price1=Double.parseDouble(priceText); //convert text to double
				
				if(price1>highestprice) 
				{
					highestprice=price1;
					index=i;
				}
			}
		
		removefromcart.get(index).click();
		Thread.sleep(2000);
        driver.findElement(By.name("updatecart")).click();
		Thread.sleep(2000);	
		String actual_url=driver.getCurrentUrl();
		if(cart.equals(actual_url)) {
				System.out.println("books which having highest price successfuly remove from shopping  cart");
			}
			else{
				System.out.println("books which having highest price not remove from shopping  cart");
			}
		 
		Thread.sleep(3000);
		 logout();
		 postCondition();
	}
}

