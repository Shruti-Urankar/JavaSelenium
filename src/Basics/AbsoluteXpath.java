package Basics;

import org.openqa.selenium. By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteXpath {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[1]/a")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[2]/a")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[3]/a/span[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[4]/a/span[1]")).click();
		Thread.sleep(2000);
		driver.close();
}

}
//write a script for dws application
//open the browser
//maximize the browser
//enter into dws side
//click register link
//fill all the details of register form
//click register button
//close the browser
//condition of only absolute xpath

//write a script for facebook application
//open the browser
//maximize the browser
//enter into facebook login page
//click create new account 
//fill all the details of signup form
//close the browser


