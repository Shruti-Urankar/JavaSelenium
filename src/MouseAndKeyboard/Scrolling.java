package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
//		act.scrollByAmount(0, 500).perform();  //It is not working 100% all the time 
//		WebElement footer = driver.findElement(By.xpath("//a[@title='Sakinalium Demo Site']"));
//		WebElement home = driver.findElement(By.xpath("//a[text()='Home']"));
//		act.scrollToElement(footer).perform();
//		Thread.sleep(2000);
//		act.scrollToElement(home).perform();
		act.scrollByAmount(0, 600).perform();
		Thread.sleep(2000);
		act.scrollByAmount(0, -600).perform();
		Thread.sleep(2000);
		driver.close();
	}

}
