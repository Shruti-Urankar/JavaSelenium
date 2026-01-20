package Pop_Up;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import UtilityClass.BaseClass;

public class Alert_SimpleAlert extends BaseClass {
	public static void main(String[] args) throws InterruptedException {
		preCondition();
		driver.findElement(By.cssSelector("input[class='button-1 search-box-button")).click();
		Alert alt = driver.switchTo().alert();
		System.out.println(alt.getText()); //It is used to fetch or get the text of alert box
		Thread.sleep(2000);
		alt.accept();  //To handle the alert we use accept method to click on OK pop up
		Thread.sleep(2000);
		driver.close();
	}
}
