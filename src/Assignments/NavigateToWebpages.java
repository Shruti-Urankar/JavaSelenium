//Open the browser 
//Maximize the browser 
//Enter into dws 
//Navigate to redBus website 
//After navigate go back to demo web shop
//After going back go to redBus 
//After going to redBus refresh the page 
//After refresh close the browser 


package Assignments;

import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToWebpages {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.navigate().to("https://www.redbus.in/");
		Thread.sleep(1000);
		driver.navigate().back();
		Thread.sleep(1000);
		driver.navigate().to("https://www.redbus.in/");
		Thread.sleep(1000);
		driver.navigate().refresh();
		Thread.sleep(1000);
		driver.close();
		
	}

}
