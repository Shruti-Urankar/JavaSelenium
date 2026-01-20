package Pop_Up;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopUp {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.ilovepdf.com/word_to_pdf");
	Thread.sleep(2000);
	//Avoid File Upload Pop-Up
	WebElement fileUpload = driver.findElement(By.xpath("//input[@type='file']"));
	fileUpload.sendKeys("C:\\Users\\Shruti\\Documents\\Acme_Preparation.docx");
	}
}



