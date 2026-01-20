package DWSTestCase;

import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class TestCase2 extends BaseClass{
	public static void main(String[] args) throws InterruptedException {
		crossBrower();
		preCondition();
		
		String facebook="https://www.facebook.com/nopCommerce";
		String expectedurl="https://demowebshop.tricentis.com/";
		driver.get(expectedurl);
		String actualurl=driver.getCurrentUrl();
		if(expectedurl.equals(actualurl))
		{
			System.out.println("im in the targeted wepage");
			Thread.sleep(2000);		
		}
		else{
			System.out.println("im not in targeted webpage");
			driver.close();
		}
		
		login();
		
		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);	
		
		String parentWindow = driver.getWindowHandle();
		
		List<WebElement> social = driver.findElements(By.xpath("//a[@target='_blank']")); //common attribute
		for (WebElement web : social) {
		     web.click();
			 Thread.sleep(1000);
		}
		
		Set<String> childs = driver.getWindowHandles(); 
		for (String win : childs) {
	            if (!win.equals(parentWindow)) {
	                driver.switchTo().window(win);
	                Thread.sleep(2000);
		
			String actual_url=driver.getCurrentUrl();
			if(facebook.equals(actual_url)) 
			{
				Thread.sleep(1000);
				driver.findElement(By.xpath("//span[text()='Create new account']")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Shruti");
				Thread.sleep(2000);
				driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("Urankar");
				Thread.sleep(2000);
				driver.findElement(By.cssSelector("#day")).sendKeys("25");
				Thread.sleep(2000);
				driver.findElement(By.cssSelector("#month")).sendKeys("Jan");
				Thread.sleep(2000);
				driver.findElement(By.cssSelector("#year")).sendKeys("2003");
				Thread.sleep(2000);
				driver.findElement(By.className("_58mt")).click();
				Thread.sleep(2000);
				driver.findElement(By.cssSelector("input[name='reg_email__']")).sendKeys("shruti@gmail.com");
				Thread.sleep(2000);
				driver.findElement(By.cssSelector("#password_step_input")).sendKeys("Shruti16");
				Thread.sleep(2000);
			}
//			else {
//				System.out.println("Not correct url");
//			}
	    }
	}
		logout();
		postCondition();	
		}
}