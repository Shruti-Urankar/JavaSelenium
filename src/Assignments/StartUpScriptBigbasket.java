package Assignments;

import org.openqa.selenium.chrome.ChromeDriver;

public class StartUpScriptBigbasket {
	public static void main(String args[]) {
		//Open the browser
		ChromeDriver driver = new ChromeDriver();
		//Maximize the browser
		driver.manage().window().maximize();
		//Enter into webpage
		driver.get("https://www.bigbasket.com/");
		//Close the browser
		driver.close();
		
	}

}
