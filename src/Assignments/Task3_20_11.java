//open the browser
//maximize the browser
//enter into dws homepage
//click login link
//verify whether i have successfully enter into login page or not
//close the browser


package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task3_20_11 {
	public static void main(String[] args) throws Exception {
		String expected_url="https://demowebshop.tricentis.com/login";
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement login = driver.findElement(By.xpath("//a[@class='ico-login']"));
		login.click();
		String actual_url=driver.getCurrentUrl();
		if(actual_url.equals(expected_url)) 
		{
			System.out.println("I have succesfully enter into login page");
		}
		else
		{
		driver.close();
		throw new Exception("I'm not in login page");
		}
		
		Thread.sleep(2000);
		driver.close();
	}
}