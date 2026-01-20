package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskOnGetText {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement communityPoll = driver.findElement(By.xpath("//strong[text()='Community poll']"));
		System.out.println("Text in targeted webElement is : " + communityPoll.getText());
		Thread.sleep(2000);
		driver.close();

}
}
