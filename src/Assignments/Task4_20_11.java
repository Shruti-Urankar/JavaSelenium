//open the browser
//maximize the browser
//enter into dws homepage
//click login 
//verify whether i have successfully enter into login page by using title 
//then pass the current credential in the email text feild
//verify whether the data is successfully added inside the email textfeild or not
//close the browser


package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task4_20_11 {

    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[text()='Log in']")).click();
        Thread.sleep(2000);
        String expectedTitle = "Demo Web Shop. Login";
        String actualTitle = driver.getTitle();
        
        if (actualTitle.equals(expectedTitle)) {
            System.out.println("Successfully entered into Login Page title is Verified");
        } else {
            System.out.println("Failed to enter into Login Page title Mismatch");
        }

        String emailValue = "shruti321@gmail.com";

        WebElement emailField = driver.findElement(By.id("Email"));
        emailField.sendKeys(emailValue);
        Thread.sleep(2000);
        String value = emailField.getAttribute("value"); 
        if (value.equals(emailValue)) {
            System.out.println("Email is successfully entered into the text field");
        } else {
            System.out.println("Email not entered correctly");
        }

        driver.close();
    }
}

