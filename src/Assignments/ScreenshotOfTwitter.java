//Write a script for twitter page
//Open the browser 
//Maximize the browser 
//Enter into your favourite person's twitter page
//Take the screenshot of only the background image and profile image 
//Close the browser

package Assignments;

import java.io.File;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotOfTwitter {
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://x.com/devdpd07");
        Thread.sleep(3000);

        WebElement background = driver.findElement(By.xpath("//a[@tabindex='-1']"));
        File From = background.getScreenshotAs(OutputType.FILE);
        File To = new File("C:\\Selenium_Practical\\com.crm.SeleniumA13\\src\\TakeScreenshot\\TwitterBackground.png");
        FileHandler.copy(From, To);

        Thread.sleep(3000);	        
        WebElement profile = driver.findElement(By.xpath("(//div[contains(@class,'r-1adg3ll')])[7]"));
        File From1 = profile.getScreenshotAs(OutputType.FILE);
        File To1 = new File("C:\\Selenium_Practical\\com.crm.SeleniumA13\\src\\TakeScreenshot\\TwitterProfile.png");
        FileHandler.copy(From1, To1);

        Thread.sleep(3000);
		driver.quit();
	}
}
