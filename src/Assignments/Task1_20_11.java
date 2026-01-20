//write script for demo web shop application
//open the browser
//maximize the browser
//enter into dws homepage
//verify the page by using title
//verify whether that login link is displaying in the dws homepage or not
//click the login link
//close the browser


package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1_20_11 {

    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        Thread.sleep(2000);
        
        driver.get("https://demowebshop.tricentis.com/");
        Thread.sleep(2000);

        String expectedTitle = "Demo Web Shop";
        String actualTitle = driver.getTitle();

        if (actualTitle.equals(expectedTitle)) {
            System.out.println("Title Verification Passed");
        } else {
            System.out.println("Title Verification Failed");
        }

        WebElement loginLink = driver.findElement(By.xpath("//a[text()='Log in']"));

        if (loginLink.isDisplayed()) {
            System.out.println("Login link is displayed on homepage");
        } else {
            System.out.println("Login link is not displayed on homepage");
        }

        loginLink.click();
        Thread.sleep(2000);

        driver.close();
    }
}

