package DWSTestCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class TestCase4 extends BaseClass {
	public static void main(String[] args) throws InterruptedException {
		crossBrower();
		preCondition();
		
		String expectedurl="https://demowebshop.tricentis.com/";
		driver.get(expectedurl);
		String actualurl=driver.getCurrentUrl();
		if(expectedurl.equals(actualurl))
		{
			System.out.println("im in the targeted wepage");
			Thread.sleep(2000);		
		}
		else{
			System.out.println("im not in targeted webpage");
			driver.close();
		}
		
		login();
		
		driver.findElement(By.linkText("Digital downloads")).click();

		WebElement sortBy = driver.findElement(By.id("products-orderby"));
		Select dropdown = new Select(sortBy);
		int size = dropdown.getOptions().size();
		System.out.println("Sort By DropDown:-");
		for(int i = 0; i < size; i++) {
			sortBy = driver.findElement(By.id("products-orderby"));
			Select sel = new Select(sortBy);
			System.out.println(sel.getOptions().get(i).getText());
			sel.selectByIndex(i);
			Thread.sleep(1000);
		}
		System.out.println("--------------------------------------------------------");
		
		WebElement display = driver.findElement(By.id("products-pagesize"));
		Select dropdown2 = new Select(display);
		int size2 = dropdown2.getOptions().size();
		System.out.println("Display DropDown:-");
		for(int i = 0; i < size2; i++) {
			display = driver.findElement(By.id("products-pagesize")); 
			Select sel = new Select(display);
			System.out.println(sel.getOptions().get(i).getText());
			sel.selectByIndex(i);
			Thread.sleep(1000);
		}
		System.out.println("--------------------------------------------------------");

		WebElement viewAs = driver.findElement(By.id("products-viewmode"));
		Select dropdown3 = new Select(viewAs);
		int size3 = dropdown3.getOptions().size();
		System.out.println("View As DropDown:-");
		for(int i = 0; i < size3; i++) {
			viewAs = driver.findElement(By.id("products-viewmode")); 
			Select sel = new Select(viewAs);
			System.out.println(sel.getOptions().get(i).getText());
			sel.selectByIndex(i);
			Thread.sleep(1000);
		}
		
		logout();
		postCondition();
	}

}