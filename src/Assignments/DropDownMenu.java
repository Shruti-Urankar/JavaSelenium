//write script for demo web shop
//open the browser
//maximize the browser
//enter into dws webpage
//click digital downloads
//in the sort by dropdown menu select all the options
//close the browser

package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownMenu {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
//		WebElement sortBy = driver.findElement(By.id("products-orderby"));
		WebElement sortBy = driver.findElement(By.xpath("//select[@name='products-orderby']"));
		Select sel = new Select(sortBy);
		List <WebElement> options = sel.getOptions();
		int i=0;
		for(WebElement web : options) {
//			sortBy = driver.findElement(By.id("products-orderby"));
			sortBy = driver.findElement(By.xpath("//select[@name='products-orderby']"));
			sel = new Select(sortBy);
			sel.selectByIndex(i++);
			Thread.sleep(2000);
		}
		driver.close();
	
	}
}
