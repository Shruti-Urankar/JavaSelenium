//write the script for qspiders demo apps
//open the browser
//maximize the browser
//enter into demoapps.qspiders
//click UI concept
//choose popup section
//go to browser window section
//in that section handle multiple window section
//click shop now
//after clicking shop now fetch the price and as well as product present each and every window
//close only the qspiders demo app page

package Assignments;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class QspidersDemoAppsPopUp {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//p[contains(text(),'UI Testing Concepts')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//section[contains(text(),'Popups')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//section[contains(text(),'Browser Windows')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[contains(text(),'Multiple Windows')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[contains(text(),'Shop Now')]")).click();
		Thread.sleep(1000);
		
		  String parentID = driver.getWindowHandle();
		  Set<String> allWindows = driver.getWindowHandles();
		  Thread.sleep(2000);
		  
	        for (String win : allWindows) {
	            driver.switchTo().window(win);
	            Thread.sleep(1000);
	            if (!win.equals(parentID)) {
	                try {
	                    WebElement productName = driver.findElement(By.xpath("//h1"));
	                    System.out.println("Product Name : " + productName.getText());
	                    Thread.sleep(1000);
	                    
	                    WebElement price = driver.findElement(By.cssSelector(".text-gray-800.font-semibold.text-lg.mb-3"));
	                    System.out.println("Price : " + price.getText());
	                    System.out.println("--------------------------------");
	                    Thread.sleep(1000);
	                } 
	                catch (Exception e) {
	                    System.out.println("No product info found in this window.");
	                }
	            }
	        }
	        Thread.sleep(1000);
	        driver.switchTo().window(parentID);
	        driver.close(); 
	}
}
