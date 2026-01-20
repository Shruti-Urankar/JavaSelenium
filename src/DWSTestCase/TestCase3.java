package DWSTestCase;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class TestCase3 extends BaseClass {
    public static void main(String[] args) throws InterruptedException {

        String expected_url = "https://demowebshop.tricentis.com/";
        crossBrower();
        preCondition();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        if (driver.getCurrentUrl().equals(expected_url)) {
            System.out.println("Successfully entered Demo Web Shop");
        } else {
            System.out.println("Incorrect URL");
        }
        login();
        String parentWindow = driver.getWindowHandle();
        driver.findElement(By.linkText("Digital downloads"))
              .sendKeys(Keys.CONTROL, Keys.ENTER);
        Set<String> allWindows = driver.getWindowHandles();
        for (String win : allWindows) {
            if (!win.equals(parentWindow)) {
                driver.switchTo().window(win);
            }
        }

        List<WebElement> addToCartButtons = driver.findElements(By.xpath("//input[@value='Add to cart']"));
        Thread.sleep(2000);
        for (WebElement button : addToCartButtons) {
            button.click();
            Thread.sleep(2000);
        }
        Thread.sleep(2000);
        driver.findElement(By.linkText("Shopping cart")).click();
        List<WebElement> prices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));

        double highestPrice = 0;
        int highestIndex = 0;

        for (int i = 0; i < prices.size(); i++) {
            double price = Double.parseDouble(prices.get(i).getText());
            if (price > highestPrice) {
                highestPrice = price;
                highestIndex = i;
            }
        }

        System.out.println("Highest price found: " + highestPrice);
        
        List<WebElement> removeCheckboxes = driver.findElements(By.name("removefromcart"));
        removeCheckboxes.get(highestIndex).click();
        driver.findElement(By.name("updatecart")).click();

        boolean isRemoved = true;
        List<WebElement> updatedPrices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));

        for (WebElement price : updatedPrices) {
            if (price.getText().equals(String.valueOf(highestPrice))) {
                isRemoved = false;
                break;
            }
        }

        if (isRemoved) {
            System.out.println("Highest price product removed successfully");
        } else {
            System.out.println("Product removal failed");
        }
        logout();
        postCondition();
    }
}