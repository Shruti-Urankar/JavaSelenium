//Assignment 4
//Open the browser
//maximize
//enter into amazon page
//search for winter clothes
//winter clothes for women
//fetch the name of the all the product and display it in console
//close the browser
package Assignments;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotOfAmazon {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.className("a-button-text")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Winter clothes for women");
		driver.findElement(By.id("nav-search-submit-button")).click();
		
		List<WebElement> products = driver.findElements(By.xpath("//div[@data-cy='title-recipe']"));

        System.out.println("Winter Clothes for Women:");
        System.out.println("--------------------------");

        for (WebElement product : products) {
            System.out.println(product.getText());
            System.out.println("------------------------------------------------------------------------------");
        }
		Thread.sleep(3000);
		driver.quit();
	}
}
