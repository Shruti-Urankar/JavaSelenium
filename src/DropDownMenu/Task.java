package DropDownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Task {
    public static void main(String[] args) throws Exception {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("C:\\\\Users\\\\Shruti\\\\Downloads\\\\demo-1.html");
        Thread.sleep(2000);
        WebElement dropdown = driver.findElement(By.id("multiple_cars"));
        Select select = new Select(dropdown);
        List<WebElement> options = select.getOptions();
		int i=0;
		for(WebElement web: options) {
			select.selectByIndex(i++);
			Thread.sleep(1000);
		}
        Thread.sleep(2000);
        WebElement selectedOption = select.getFirstSelectedOption();
        System.out.println("Selected option: " + selectedOption.getText());
        Thread.sleep(2000);
        
        List<WebElement> selectedOptions = select.getAllSelectedOptions();
        System.out.println("Selected option: " + selectedOptions);
        Thread.sleep(2000);
        
        WebElement selectElement = select.getWrappedElement();
        System.out.println("Selected option: " + selectElement.getText());
        Thread.sleep(2000);
        driver.close();
    }
}


//write script for demo web shop
//open the browser
//maximize the browser
//enter into dws webpage
//click digital downloads
//in the sort by dropdown menu select all the options
//close the browser


//write script for demo web shop
//open the browser
//maximize the browser
//enter into dws webpage
//do login
//click apparel shoes 
//add all the product into shopping cart
//remove the product which is having highest price
//check whether the product is successfully removed or not
//logout
//close the browser