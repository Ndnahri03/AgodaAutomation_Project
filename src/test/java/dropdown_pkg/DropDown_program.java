package dropdown_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DropDown_program {

    ChromeDriver driver;
    WebDriverWait wait;

    @Before
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.agoda.com");
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Close popup if it appears
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@aria-label='Close']"))).click();
        } catch (TimeoutException e) {
            System.out.println("Popup not displayed");
        }
    }

    @Test
    public void destinationDropdown() {

        try {
            // Click destination input box
            WebElement destination = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@aria-label='Enter a destination or property']")));
            destination.click();

            // Type city name
            destination.sendKeys("Chennai");

            // Wait for dropdown suggestions and select first option
            WebElement firstOption = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//li[@data-element-name='search-item']")));
            firstOption.click();

            System.out.println("Destination selected from dropdown");

        } catch (TimeoutException e) {
            System.out.println("Element not found within the wait time: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}






    

   