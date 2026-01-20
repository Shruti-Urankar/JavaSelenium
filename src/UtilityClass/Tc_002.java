package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Tc_002 extends BaseClass {
	public static void main(String[] args) throws Exception {
		preCondition();
		Thread.sleep(2000);
		login();
		Thread.sleep(2000);
		
		WebElement cart = driver.findElement(By.className("cart-label"));
		if (cart.isEnabled()) {
			System.out.println("ShoppingCart Link is Enabled and Testcase is pass");
			cart.click();			
		}
		else {
			driver.close();
			throw new Exception("ShoppingCart Link is not Enabled and Testcase is fail");
		}
		Thread.sleep(2000);
		logout();
		postCondition();
	}

}