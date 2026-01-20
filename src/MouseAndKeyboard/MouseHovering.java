package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHovering {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		WebElement genz = driver.findElement(By.xpath("//a[@data-group='genz']"));
		//act.moveToElement(genz).perform();
		WebElement genz1 = driver.findElement(By.xpath("//a[@data-reactid='841']"));
		System.out.println(genz1.isDisplayed());
		//act.click(genz1).perform();
		//act.moveToElement(genz).click(genz1).perform();
		act.moveToElement(genz).perform();
		Thread.sleep(2000);
		System.out.println(genz1.isDisplayed());
		
	}
}
