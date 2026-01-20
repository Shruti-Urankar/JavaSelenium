package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendValuesInSearchField {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		WebElement searchField = driver.findElement(By.id("small-searchterms"));
		act.sendKeys(searchField, "Shoes").perform();
		Thread.sleep(2000);
		driver.close();
	}

}

//write script for qspiders demo app 
//Open the browser
//maximize the browser
//enter into demoapps.qspiders page
//click ui testing concept
//handle or write the script for all mouse actions webelements
//perform actions on drag position and drag multiple
//close the browser

