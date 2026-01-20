package MouseAndKeyboard;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		 List<WebElement> elements = List.of(
	                driver.findElement(By.id("angular")),
	                driver.findElement(By.id("mongo")),
	                driver.findElement(By.id("node"))
	        );
	        WebElement target = driver.findElement(By.id("droparea"));
	        Random random = new Random();
	        for(int i = 0; i < 9; i++) {   
	            int index = random.nextInt(elements.size()); 
	            WebElement randomElement = elements.get(index);

	            act.dragAndDrop(randomElement, target).perform();
	            Thread.sleep(1000);
	        }
	}
}
