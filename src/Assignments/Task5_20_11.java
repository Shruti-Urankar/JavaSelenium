//open the browser
//maximize the browser
//enter into dws homepage
//click login link
//verify the login page by using url
//send the current credential to the password feild
//check whether the data is successfully added inside the password feild or not
//close the browser

package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task5_20_11 {

    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[text()='Log in']")).click();
        Thread.sleep(2000);
        String expectedURL = "https://demowebshop.tricentis.com/login";
        String actualURL = driver.getCurrentUrl();

        if (actualURL.equals(expectedURL)) {
            System.out.println("Successfully entered Login Page & URL Verified");
        } else {
            System.out.println("Failed to enter Login Page & URL Mismatch");
        }
        
        String passwordValue = "Shrui!123";

        WebElement passwordField = driver.findElement(By.id("Password"));
        passwordField.sendKeys(passwordValue);
        Thread.sleep(2000);
        String typedPassword = passwordField.getAttribute("value");

        if (typedPassword.equals(passwordValue)) {
            System.out.println("Password is successfully entered into the text field");
        } else {
            System.out.println("Password not entered correctly");
        }
        driver.close();
    }
}

