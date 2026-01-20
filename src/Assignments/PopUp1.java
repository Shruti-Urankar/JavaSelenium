//write script for prompt pop up
//open the browser
//maximize the browser
//enter into demo.automation testing page
//click alert with textbox
//click the button to demonstrate the prompt box
//send your name to the alert box
//press ok button
//verify whether the data is successfully pass inside the alert box or not
//close the browser

package Assignments;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopUp1 {

			public static void main(String[] args) throws InterruptedException {			
				ChromeDriver driver=new ChromeDriver();
				driver.manage().window().maximize();
				driver.get("https://demo.automationtesting.in/Alerts.html");
				
				//simple alert
				driver.findElement(By.xpath("//a[text()='Alert with OK ']")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[contains(text(),'click the button to display an  alert box:')]")).click();
				Alert alt=driver.switchTo().alert();
				Thread.sleep(2000);
				alt.accept();
				Thread.sleep(2000);
				
				//confirmation alert
				driver.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[contains(text(),'click the button to display a confirm box ')]")).click();
				alt.dismiss();
				
				//prompt Alert
				driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[text()='click the button to demonstrate the prompt box ']")).click();
		        Thread.sleep(2000);
				alt.sendKeys("divya");
		        Thread.sleep(2000);
				alt.accept();
				System.out.println(alt.getText());
				
				driver.close();
	}

}
