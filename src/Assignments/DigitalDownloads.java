package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DigitalDownloads {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		Thread.sleep(2000);
		WebElement album=driver.findElement(By.xpath("//a[text()='3rd Album']/../following-sibling::div[3]/div/span"));
		System.out.println(album.getText());
		Thread.sleep(2000);
		
		WebElement music=driver.findElement(By.xpath("//a[text()='Music 2']/../following-sibling::div[3]/div/span"));
		System.out.println(music.getText());
		Thread.sleep(2000);
		
		WebElement music2=driver.findElement(By.xpath("(//a[text()='Music 2']/../following-sibling::div[3]/div/span)[2]"));
		System.out.println(music2.getText());
		Thread.sleep(2000);
		driver.close();
	}

}

//Write a script for dws 
//open the browser 
//Maximize the browser 
//Enter into dws home page
//Click digital downloads
//Fetch all the price of the digital downloads product and display it in the console

