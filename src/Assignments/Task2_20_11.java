 //open the browser
//maximize the browser
//enter into dws homepage
//verify the page by using title
//verify whether the login link is enabled or not
//click the login link
//close the browser

package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2_20_11 {
    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        String expectedTitle = "Demo Web Shop";
        String actualTitle = driver.getTitle();
        
        if (actualTitle.contains(expectedTitle)) {
            System.out.println("Title verification Passed");
        } else {
            System.out.println("Title verification Failed");
        }

        WebElement loginLink = driver.findElement(By.xpath("//a[text()='Log in']"));

        if (loginLink.isEnabled()) {
            System.out.println("Login link is Enabled");
        } else {
            System.out.println("Login link is not Enabled");
        }

        loginLink.click();
        Thread.sleep(2000);

        driver.close();
    }
}