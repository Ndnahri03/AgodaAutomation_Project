package radiobtn_checkbox_pkg;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class RadiobtnCheckbox_pgm {

    @Test
    public void checkboxOnAgoda() {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.agoda.com");

        // Explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            // Enter destination
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("autoCompleteInput")  
            ));
            searchBox.sendKeys("Paris");


            // Click the search button
            WebElement searchBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@data-element-name='search-button']")
            ));
            searchBtn.click();

            // Wait for results page to load
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("div[data-selenium='hotel-list']")  // Example container for hotel results
            ));

            // Click a filter checkbox (Free cancellation)
            WebElement freeCancelCheckbox = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[text()='Free cancellation']/preceding-sibling::input")
            ));
            if (!freeCancelCheckbox.isSelected()) {
                freeCancelCheckbox.click();
            }

            
            Thread.sleep(5000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}

    

