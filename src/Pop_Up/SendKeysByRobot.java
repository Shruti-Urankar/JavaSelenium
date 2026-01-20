package Pop_Up;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysByRobot {
	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		Robot bot = new Robot();
		bot.keyPress(KeyEvent.VK_S);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_H);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_R);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_I);
		Thread.sleep(1000);
		
		bot.keyRelease(KeyEvent.VK_S);
		bot.keyRelease(KeyEvent.VK_H);
		bot.keyRelease(KeyEvent.VK_R);
		bot.keyRelease(KeyEvent.VK_I);
		Thread.sleep(2000);
		driver.quit();
	}
	

}
