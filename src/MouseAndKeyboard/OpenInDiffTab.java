package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenInDiffTab {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		WebElement books = driver.findElement(By.xpath("//a[contains(text(),'Books')]"));
		act.keyDown(Keys.CONTROL).click(books).perform();
		Thread.sleep(2000);
		WebElement computers = driver.findElement(By.xpath("//a[contains(text(),'Computers')]"));
		act.keyDown(Keys.SHIFT).click(computers).perform();
		
	}
}

