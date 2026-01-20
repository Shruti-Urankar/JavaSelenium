//write the script for register module
//open the browser
//maximize the browser
//enter into dws homepage
//click the register link
//fill all the details of register form
//click register button
//close the browser
//condition is 1)dont use any webelement and webelements methods
//2)create a dynamic mail


//write script for login
//open the browser
//maximize the browser
//enter into dws
//click login link
//after clicking fill all the details of login after filling close the browser
//condition is 1)register email data should be done with login


package UtilityClass;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestCase {
    public static ChromeDriver driver = null;

    public static void preCondition() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("https://demowebshop.tricentis.com/");
    }

    public static void register() throws InterruptedException {
        Actions act = new Actions(driver);

        for (int i = 0; i < 2; i++) {
            act.sendKeys(Keys.TAB).perform();
            Thread.sleep(500);
        }

        act.sendKeys(Keys.ENTER).perform();
        Thread.sleep(1000);

        for (int i = 0; i < 25; i++) {
            act.sendKeys(Keys.TAB).perform();
            Thread.sleep(200);
        }
        act.sendKeys("Shruti").perform();

        act.sendKeys(Keys.TAB).perform();  
        act.sendKeys("Urankar").perform();

        act.sendKeys(Keys.TAB).perform();  
        act.sendKeys("shruti123@gmail.com").perform();

        act.sendKeys(Keys.TAB).perform();   
        act.sendKeys("Test@123").perform();

        act.sendKeys(Keys.TAB).perform();   
        act.sendKeys("Test@123").perform();

        act.sendKeys(Keys.TAB).perform();   
        act.sendKeys(Keys.ENTER).perform();

        Thread.sleep(3000);
    }

    public static void main(String[] args) throws InterruptedException {
        preCondition();
        register();
    }
}
