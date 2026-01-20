//Open the browser 
//Maximize browser 
//Enter into dws
//After entering click digital downloads section
//After clicking add all the products which is present in digital downloads in shopping cart 
//Product should be add using find elements 
//Remove the product which 1 has highest price 
//Close browser


package Assignments;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsTask {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		List<WebElement> product = driver.findElements(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']"));

		for(WebElement web : product) {
			web.click();
			Thread.sleep(2000);
		}
		driver.findElement(By.xpath("//a[contains(text(),'Jewelry')]")).click();
		List<WebElement> product1 = driver.findElements(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']"));
		for(WebElement web : product1) {
			web.click();
			Thread.sleep(2000);
		}
		
		driver.findElement(By.xpath("//span[contains(text(),'Shopping cart')]")).click();
		Thread.sleep(2000);
		List<WebElement> price = driver.findElements(By.xpath("//td[@class='unit-price nobr']"));
		List<WebElement> removeProduct = driver.findElements(By.xpath("//td[@class='remove-from-cart']"));
		
        double highestPrice = 0;
        int indexOfHighest = 0;

        for (int i = 0; i < price.size(); i++) {
            String priceText = price.get(i).getText();
            double price1 = Double.parseDouble(priceText);

            if (price1 > highestPrice) {
                highestPrice = price1;
                indexOfHighest = i;
            }
        }
        removeProduct.get(indexOfHighest).click();
        Thread.sleep(1000);
        driver.findElement(By.name("updatecart")).click();
        Thread.sleep(2000);
        driver.close();
		
	}

}


//write script for dws homepage
//open the browser
//maximize the browser
//enter demo web shop(dws)
//click gift card product page
//add all products to the shopping cart
//close the browser
