package DWSTestCase;

import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class TestCase5 extends BaseClass{
	public static void main(String[] args) throws InterruptedException {
		crossBrower();
		preCondition();
		
		String twitter="https://x.com/nopCommerce";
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
		
		List<WebElement> social = driver.findElements(By.xpath("//a[@target='_blank']")); 
		for (WebElement web : social) {
		     web.click();
			 Thread.sleep(1000);
		}
		
		Set<String> childs = driver.getWindowHandles(); 
		for (String win : childs) {
	            if (!win.equals(parentWindow)) 
	            {
	                driver.switchTo().window(win);
	                Thread.sleep(2000);
		
			String actual_url=driver.getCurrentUrl();
			if(twitter.equals(actual_url))
			{
			Thread.sleep(4000);
			WebElement createAcc=driver.findElement(By.xpath("//span[contains(text(),'Create account')]"));
			createAcc.click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@autocomplete='name']")).sendKeys("Shruti");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@autocomplete='email']")).sendKeys("shruti@gmail.com");
			Thread.sleep(2000);
			WebElement singleSelect = driver.findElement(By.id("SELECTOR_1"));
			Select sel = new Select(singleSelect);
			sel.selectByVisibleText("January");
			Thread.sleep(2000);
			WebElement singleSelect2 = driver.findElement(By.id("SELECTOR_2"));
			Select sel2 = new Select(singleSelect2);
			sel2.selectByVisibleText("25");
			Thread.sleep(2000);
			WebElement singleSelect3 = driver.findElement(By.id("SELECTOR_3"));
			Select sel3 = new Select(singleSelect3);
			sel3.selectByVisibleText("2003");
			Thread.sleep(2000);
			}
//			else {
//				System.out.println("Not correct url");
//			}
	    }
	}
		driver.switchTo().window(parentWindow);
		logout();
		postCondition();
		}
}
