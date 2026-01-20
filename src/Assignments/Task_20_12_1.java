//Open the browser 
//Maximize 
//Enter into dws home page 
//Do login 
//After login open the products in diff tab like books computer electronics apperal and shoes open all 7 products 
//After opening check how many child browser is open 
//Logout dws page 
//Close

package Assignments;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import UtilityClass.BaseClass;

public class Task_20_12_1 extends BaseClass {
		public static void main(String[] args) throws InterruptedException {
			
			preCondition();
			login();
			int count = 0;
			
			List<WebElement> links = driver.findElements(By.xpath("//ul[@class='top-menu']/li/a"));
			Actions act=new Actions(driver);
			for (WebElement web : links) {
				act.keyDown(Keys.CONTROL).click(web).perform();
				Thread.sleep(2000);
				count++;
			}
			
			System.out.println("No. of Child browser : "+count);
			logout();
			postCondition();
	}
}

