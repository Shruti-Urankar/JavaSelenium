//open the browser
//maximize the browser
//enter into demowebshop 
//after entering scroll down then
//click facebook, twitter, youtube, google++ links which is present in footer page
//click create account in twitter page
//quit

//in facebook fill the details of email address and password
//in twitter click create account fill the details of create account form
//in youtube send any vlogger name page inside the textfield and search
//in google+ do mouse hover to the admin and security and after mouse hovering click google valt print successfully enetr into valt
//go back to dws page after going back send jwellery inside the textfield and search for the jwellery then close all the webpages




package Pop_Up;

import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleFooterOptions {
	public static void main(String[] args) throws InterruptedException {
		String twi_Url="https://x.com/nopCommerce";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Actions act = new Actions(driver);
		
	WebElement scroll = driver.findElement(By.xpath("//a[contains(text(),'nopCommerce')]"));
		act.scrollToElement(scroll).perform();
		List<WebElement> pages =  driver.findElements(By.xpath("//a[@target='_blank']"));
		
		 for (WebElement web : pages) {
			 act.keyDown(Keys.CONTROL).click(web).perform();
			 Thread.sleep(1000);
		}
		 Thread.sleep(1000);
			Set<String> childs = driver.getWindowHandles();
			for (String str : childs) {
				driver.switchTo().window(str);
				String Actual_url =driver.getCurrentUrl();
				if (twi_Url.equals(Actual_url)) {
					Thread.sleep(1000);
					WebElement createAcc = driver.findElement(By.xpath("//span[contains(text(),'Create account')]"));
					createAcc.click();
					Thread.sleep(2000);
				}
				
			}
			Thread.sleep(1500);
			driver.quit();
	}
}
