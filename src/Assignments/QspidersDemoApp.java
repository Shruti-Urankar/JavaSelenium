package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class QspidersDemoApp {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoapps.qspiders.com");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div//p[contains(text(),'UI Testing')]")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//section[contains(text(),'Mouse Actions')]")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//section[contains(text(),'Drag & Drop')]")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[contains(text(),'Drag Position')]")).click();
        Thread.sleep(2000);
        Actions act = new Actions(driver);
        //Drag Position
        WebElement mobileCharger = driver.findElement(By.xpath("//div[contains(text(),'Mobile Charger')]"));
        WebElement mobileCover = driver.findElement(By.xpath("//div[contains(text(),'Mobile Cover')]"));
        WebElement laptopCharger = driver.findElement(By.xpath("//div[contains(text(),'Laptop Charger')]"));
        WebElement laptopCover = driver.findElement(By.xpath("//div[contains(text(),'Laptop Cover')]"));
        WebElement mobileAccessories = driver.findElement(By.xpath("//div[contains(text(),'Mobile Accessories')]"));
        WebElement laptopAccessories = driver.findElement(By.xpath("//div[contains(text(),'Laptop Accessories')]"));
        act.dragAndDrop(mobileCharger, mobileAccessories).perform();
        act.dragAndDrop(mobileCover, mobileAccessories).perform();
        act.dragAndDrop(laptopCharger, laptopAccessories).perform();
        act.dragAndDrop(laptopCover, laptopAccessories).perform();
        Thread.sleep(2000);
        //Drag Multiple
        driver.findElement(By.xpath("//a[contains(text(),'Drag Multiple')]")).click();
        Thread.sleep(2000);
        WebElement mobileCharger1 = driver.findElement(By.xpath("//div[contains(text(),'Mobile Charger')]"));
        WebElement mobileCover1 = driver.findElement(By.xpath("//div[contains(text(),'Mobile Cover')]"));
        WebElement laptopCharger1 = driver.findElement(By.xpath("//div[contains(text(),'Laptop Charger')]"));
        WebElement laptopCover1 = driver.findElement(By.xpath("//div[contains(text(),'Laptop Cover')]"));
        WebElement mobileAccessories1 = driver.findElement(By.id("dropZone1"));
        WebElement laptopAccessories1 = driver.findElement(By.id("dropZone2"));
        act.click(mobileCharger1).clickAndHold(mobileCharger1).release(mobileAccessories1).perform();
        

    }
}