//open the browser
//maximize the browser
//enter into omayo.blogspot.com page
//after entering into the page click dropdown element present in footer section
//after clicking click facebook open this into different page
//after clicking facebook click create new account
//after that go back to omayo.blogspot page
//click timer enabled button read the text of the popup after reading handle the popup by pressing ok
//close the browser

package Synchronization;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OmayoTask {
	public static void main(String[] args) throws InterruptedException {
//		ChromeDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.get("https://omayo.blogspot.com/");
//		driver.findElement(By.className("dropbtn")).click();
//		driver.findElement(By.xpath("//a[contains(text(),'Facebook')]")).click();
//		driver.findElement(By.xpath("//a[contains(text(),'Create new account')]")).click();
//		driver.navigate().to("https://omayo.blogspot.com/");
//		driver.findElement(By.id("timerButton")).click();
//		Alert alt = driver.switchTo().alert();
//		System.out.println(alt.getText());
//		alt.accept(); 
//		driver.close();

				String facebookUrl = "https://www.facebook.com/";
				ChromeDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
				driver.get("https://omayo.blogspot.com/");
				String parent = driver.getWindowHandle();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[@class='dropbtn']")).click();
				WebElement facebook = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Facebook')]")));
				Actions act = new Actions(driver);
				act.keyDown(Keys.CONTROL).click(facebook).perform();
				Set<String> childs = driver.getWindowHandles();
				for(String str : childs) {
					driver.switchTo().window(str);
					String actual_url = driver.getCurrentUrl();
					if(actual_url.equals(facebookUrl)) 
					{
						driver.findElement(By.xpath("//a[contains(text(),'Create new account')]")).click();
					}
				}
				driver.switchTo().window(parent);
				driver.navigate().refresh();
				WebElement button3 = wait.until(ExpectedConditions.elementToBeClickable(By.id("timerButton")));
				button3.click();
				Alert alt = driver.switchTo().alert();
				System.out.println(alt.getText());
				alt.accept();
				Thread.sleep(3000);
				driver.quit();
		}
}
