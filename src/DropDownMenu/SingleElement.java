package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleElement {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("C:\\Users\\Shruti\\Downloads\\demo-1.html");
		Thread.sleep(2000);
		WebElement singleSelect = driver.findElement(By.id("standard_cars"));
		Select sel = new Select(singleSelect);
		sel.selectByVisibleText("BMW");
		Thread.sleep(2000);
		sel.selectByValue("jgr");
		Thread.sleep(2000);
		sel.selectByIndex(7);
		Thread.sleep(2000);
//		sel.deselectByVisibleText("BMW");      //UnsupportedOperationException
//		Thread.sleep(2000);
//		sel.deselectByValue("jgr");
//		Thread.sleep(2000);
//		sel.deselectByIndex(7);
//		Thread.sleep(2000);
		if(sel.isMultiple()) {
			System.out.println("Given dropdown menu is Multi select");
			sel.deselectByIndex(7);
		}
		else {
			System.out.println("Given dropdown menu is Single select");
		}
		Thread.sleep(2000);
		driver.close();
	}

}
