//Assignment
	//open the browser
	//maximize the browser
	//enter into demo web shop
	//after entering scroll down
	//click facebook,twitter,youtube,google++ which is present in footer page
	//in facebook fill the details of email address and password
	//in twitter click create account fill the details of create account form
	//in youtube send any vlogger name inside inside the search textfield and search 
	//in google+ do mouse hover to the admin and security and after mouse hovering click google valt print successfully enter into valt
	//go back to the dws page after going back send jwellery inside the textfield and search for the jwellery then close all the webpages

package Assignments;

import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleFooterOptions1 {
	
		public static void main(String[] args) throws InterruptedException {
			
			String facebook="https://www.facebook.com/nopCommerce";
			String twitter="https://x.com/nopCommerce";
			String youtube="https://www.youtube.com/user/nopCommerce";
			String google="https://workspaceupdates.googleblog.com/";
			
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demowebshop.tricentis.com/");
			Thread.sleep(2000);
			
			Actions act=new Actions(driver);
			act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
			Thread.sleep(2000);
			
			List<WebElement> social=driver.findElements(By.xpath("//a[@target='_blank']")); //common attribute
			for (WebElement web : social) {
			     web.click();
				Thread.sleep(1000);
			}
			Thread.sleep(2000);	
			
			String parent=driver.getWindowHandle();
			Set<String> childs = driver.getWindowHandles(); //switch to child pages
			
			for (String string : childs) 
			{
				driver.switchTo().window(string);
				//verification
				String actual_url=driver.getCurrentUrl();
				if(facebook.equals(actual_url)) 
				{
					Thread.sleep(1000);
				     driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("abc12@gmail.com");
				     Thread.sleep(2000);
					driver.findElement(By.xpath("(//input[@name='pass'])[2]")).sendKeys("abc123");

				}
				else if(twitter.equals(actual_url))
				{
					Thread.sleep(4000);
					WebElement createAcc=driver.findElement(By.xpath("//span[contains(text(),'Create account')]"));
					createAcc.click();
					Thread.sleep(3000);
					driver.findElement(By.xpath("//input[@autocomplete='name']")).sendKeys("Shruti");
					Thread.sleep(2000);
					driver.findElement(By.xpath("//input[@autocomplete='email']")).sendKeys("shruti@gmail.com");
					Thread.sleep(2000);
				}
				else if(youtube.equals(actual_url)) 
				{
					driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys("Technical Guruji");
					driver.findElement(By.xpath("//button[@title='Search']")).click();
					Thread.sleep(2000);
				}
				else if (google.equals(actual_url)) 
				{
					Thread.sleep(4000);
					Actions act1 = new Actions(driver);
					WebElement el1=driver.findElement(By.xpath("//a[contains(text(),'Admin & Security')]"));
					WebElement el2=driver.findElement(By.xpath("//a[contains(text(),'Google Vault')]"));
	                act1.moveToElement(el1).perform();
	                Thread.sleep(3000);
	                act1.moveToElement(el2).perform();
	                Thread.sleep(2000);
					
				} 
				Thread.sleep(4000);
				driver.close();
					
			}
			
//			Thread.sleep(2000);
//			driver.switchTo().window(parent);
//			System.out.println("return to dwss");
//			Thread.sleep(4000);
//			driver.quit();
			
		}

}


