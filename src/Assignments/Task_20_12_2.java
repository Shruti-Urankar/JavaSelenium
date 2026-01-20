//		1.Open the browser 
//		2.Maximize 
//		3.enter 
//		4.Click jwellery product 
//		5.Add create your own jwellery in shopping cart 
//		6.In material select silver 1mm pass some length in cm like 50 
//		Choose heart in pendent section 
//		Change the quantity to 2
//		7.Add product in shopping cart 
//		8.After adding check weather the product is successfuly added inside shopping cart or not 

package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Task_20_12_2 extends BaseClass {
	public static void main(String[] args) throws InterruptedException {		
		preCondition();
		login();
		driver.findElement(By.linkText("Jewelry")).click();
				Thread.sleep(1000);
			    driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
			    Thread.sleep(2000);
			    WebElement singleSelect = driver.findElement(By.id("product_attribute_71_9_15"));
				Select sel=new Select(singleSelect);
				sel.selectByVisibleText("Silver (1 mm)");
				Thread.sleep(1000);
				driver.findElement(By.xpath("//input[@id='product_attribute_71_10_16']")).sendKeys("50");
				Thread.sleep(2000);
				driver.findElement(By.xpath("//input[@value='49']")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//input[@value='1']")).clear();
				driver.findElement(By.xpath("//input[@value='1']")).sendKeys("2");
				Thread.sleep(2000);
			    driver.findElement(By.xpath("//input[@data-productid='71']")).click();
				
			    driver.findElement(By.linkText("Shopping cart")).click();
				Thread.sleep(2000);
				
				WebElement productName =
				        driver.findElement(By.xpath("//a[@class='product-name']"));

				// Verification
				if (productName.isDisplayed()) {
				    System.out.println("PASS: Create Your Own Jewelry is present in Shopping Cart");
				} else {
				    System.out.println("FAIL: Product not found in Shopping Cart");
				}
				logout();
				postCondition();
			
			}

	}

