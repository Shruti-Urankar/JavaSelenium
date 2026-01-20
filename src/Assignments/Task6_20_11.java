//open the browser
//maximize the browser
//enter into dws homepage
//click login link
//fill email and password field with current credential
//after filling click login
//verify whether the login is successful or not
//close the browser

package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task6_20_11 {

    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[text()='Log in']")).click();
        Thread.sleep(2000);
        String email = "shruti321@gmail.com";     
        String password = "Shrui!123";           

        WebElement emailField = driver.findElement(By.id("Email"));
        emailField.sendKeys(email);

        WebElement passwordField = driver.findElement(By.id("Password"));
        passwordField.sendKeys(password);
        
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
        Thread.sleep(2000);
        boolean isLoggedIn = false;
        try {
            WebElement logoutLink = driver.findElement(By.xpath("//a[text()='Log out']"));
            isLoggedIn = logoutLink.isDisplayed();
        } catch (Exception e) {
            isLoggedIn = false;
        }

        if (isLoggedIn) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }
        driver.close();
    }
}

