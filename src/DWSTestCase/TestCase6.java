package DWSTestCase;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class TestCase6 extends BaseClass{
	
	public static void main(String[] args) throws InterruptedException  {
		String Expected_url="https://demowebshop.tricentis.com/";
		String faceBook_url="https://www.facebook.com/nopCommerce";
		String twitter_url="https://x.com/nopCommerce";
		crossBrower();
		preCondition();
		String parentWindow = driver.getWindowHandle();
		driver.get(Expected_url);
		String Actual_url =driver.getCurrentUrl();
		
		if(Actual_url.equals(Expected_url))
		{
			System.out.println("Successfully entered Demo Web Shop");
			
			login();
			Actions act = new Actions(driver);
			act.scrollByAmount(0, 8000).perform();
			
			List<WebElement> pages = driver.findElements(By.xpath("//a[@target='_blank']"));
			for (WebElement web : pages) {
				
				act.keyDown(Keys.CONTROL).click(web).perform();
				Thread.sleep(1000);
			}
			Set<String> childs= driver.getWindowHandles();
			for (String str : childs) {
				driver.switchTo().window(str);
				Thread.sleep(1000);
				String actual_url = driver.getCurrentUrl();
				
				if (faceBook_url.equals(actual_url)) {
					
					Thread.sleep(5000);
					WebElement Create_new_Account = driver.findElement(By.xpath("//div[@class='x1rg5ohu']"));
					Create_new_Account.click();
					
				}
				else if (twitter_url.equals(actual_url)) {
					Thread.sleep(5000);
					WebElement createAcc = driver.findElement(By.xpath("//span[contains(text(),'Create account')]"));
					createAcc.click();					
				}
			}	
		}
		else {
			System.out.println("Incorrect URL");
		}
		
		Set<String> allWindows = driver.getWindowHandles();
		
		for (String window : allWindows) {
		    if (!window.equals(parentWindow)) {
		        driver.switchTo().window(window);
		        driver.close(); 
		    }
		}
	}
}
