package DropDownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelect1By1 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("C:\\\\Users\\\\Shruti\\\\Downloads\\\\demo-1.html");
		Thread.sleep(2000);
		WebElement singleSelect = driver.findElement(By.id("standard_cars"));
		Select sel = new Select(singleSelect);
//		for(int i=0; i<12; i++) {
//			sel.selectByIndex(i);
//		}
		List<WebElement> options = sel.getOptions();
		int i=0;
		for(WebElement web: options) {
			sel.selectByIndex(i++);
			Thread.sleep(1000);
		}
		Thread.sleep(2000);
		driver.close();	
	}
}

