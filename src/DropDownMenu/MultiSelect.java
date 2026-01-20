package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelect {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("C:\\Users\\Shruti\\Downloads\\demo-1.html");
		Thread.sleep(2000);
		WebElement multiSelect = driver.findElement(By.id("multiple_cars"));
		Select sel = new Select(multiSelect);
		sel.selectByVisibleText("Audi");
		Thread.sleep(2000);
		sel.selectByValue("bmw");
		Thread.sleep(2000);
		sel.selectByIndex(3);
		Thread.sleep(2000);
//		sel.deselectByVisibleText("Audi");
//		Thread.sleep(2000);
//		sel.deselectByValue("bmw");
//		Thread.sleep(2000);
//		sel.deselectByIndex(3);
//		Thread.sleep(2000);
		sel.deselectAll();
		Thread.sleep(2000);
		driver.close();
	}

}


