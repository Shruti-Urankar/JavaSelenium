//write script for myntra webpage
//open the browser
//maximize the browser
//enter into myntra webpage
//do mouse hovering for all the sections like men,women,kids,home,beauty,genz,studio
//close the browser

package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Myntra {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
//		    WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
//	        WebElement women = driver.findElement(By.xpath("//a[@data-group='women']"));
//	        WebElement kids = driver.findElement(By.xpath("//a[@data-group='kids']"));
//	        WebElement home = driver.findElement(By.xpath("//a[@data-group='home']"));
//	        WebElement beauty = driver.findElement(By.xpath("//a[@data-group='beauty']"));
//	        WebElement genz = driver.findElement(By.xpath("//a[@data-group='genz']"));
//	        WebElement studio = driver.findElement(By.xpath("//a[@data-group='studio']"));
//	        
//	        act.moveToElement(men).perform();
//	        Thread.sleep(1000);
//	        act.moveToElement(women).perform();
//	        Thread.sleep(1000);
//	        act.moveToElement(kids).perform();
//	        Thread.sleep(1000);
//	        act.moveToElement(home).perform();
//	        Thread.sleep(1000);
//	        act.moveToElement(beauty).perform();
//	        Thread.sleep(1000);
//	        act.moveToElement(genz).perform();
//	        Thread.sleep(1000);
//	        act.moveToElement(studio).perform();
//	        Thread.sleep(2000);
		List<WebElement> nav = driver.findElements(By.xpath("//header[@id='desktop-header-cnt']"));
		act.moveToElement((WebElement) nav).perform();
	        driver.close();

	}

}
