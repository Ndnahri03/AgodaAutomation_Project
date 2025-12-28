//package datepicker_pkg;
//
//	import java.time.Duration;
//
//	import org.openqa.selenium.By;
//	import org.openqa.selenium.WebDriver;
//	import org.openqa.selenium.WebElement;
//	import org.openqa.selenium.chrome.ChromeDriver;
//	import org.openqa.selenium.support.ui.ExpectedConditions;
//	import org.openqa.selenium.support.ui.WebDriverWait;
//	import org.testng.annotations.AfterClass;
//	import org.testng.annotations.BeforeClass;
//	import org.testng.annotations.Test;
//
//	public class DatePicker_pgm {
//
//	    WebDriver driver;
//	    WebDriverWait wait;
//
//	    @BeforeClass
//	    public void setup() {
//	        driver = new ChromeDriver();
//	        driver.manage().window().maximize();
//	        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//	    }
//
//	    @Test
//	    public void selectDatesOnAgoda() {
//
//	        driver.get("https://www.agoda.com/");
//
//	        // Click date picker
//	        WebElement dateField = wait.until(
//	                ExpectedConditions.elementToBeClickable(
//	                        By.xpath("//div[@data-element-name='check-in-box']")
//	                ));
//	        dateField.click();
//
//	        // Select CHECK-IN date
//	        WebElement checkInDate = wait.until(
//	                ExpectedConditions.elementToBeClickable(
//	                        By.xpath("//span[@data-date='2025-01-10']")
//	                ));
//	        checkInDate.click();
//
//	        // Select CHECK-OUT date
//	        WebElement checkOutDate = wait.until(
//	                ExpectedConditions.elementToBeClickable(
//	                        By.xpath("//span[@data-date='2025-01-15']")
//	                ));
//	        checkOutDate.click();
//	    }
//
//	    @AfterClass
//	    public void tearDown() {
//	        driver.quit();
//	    }
//	}
//
//
//
//package datepicker_pkg;
//
//
//import java.time.Duration;
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//
//public class  DatePicker_pgm{

//    WebDriver driver;
//    WebDriverWait wait;
//
//    @BeforeClass
//    public void setUp() {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//    }
//
//    @Test
//    public void selectCheckInAndCheckOutDates() {
//
//        driver.get("https://www.agoda.com");
//
//        // Close popup if it appears
//        try {
//            wait.until(ExpectedConditions.elementToBeClickable(
//                    By.xpath("//button[@aria-label='Close']"))).click();
//        } catch (Exception e) {
//            // Popup not present – safe to ignore
//        }

//        // Open date picker
//        WebElement datePicker = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//div[contains(@class,'DatePickerTextField')]")
//                ));
//        datePicker.click();
//
//        // Calculate dynamic dates
//        LocalDate checkIn = LocalDate.now().plusDays(5);
//        LocalDate checkOut = LocalDate.now().plusDays(10);
//
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//        String checkInDate = checkIn.format(formatter);
//        String checkOutDate = checkOut.format(formatter);
//
//        // Select Check-In date
//        WebElement checkInElement = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//span[@data-selenium-date='" + checkInDate + "']")
//                ));
//        checkInElement.click();

//        // Select Check-Out date
//        WebElement checkOutElement = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//span[@data-selenium-date='" + checkOutDate + "']")
//                ));
//        checkOutElement.click();
//    }
//
//    @AfterClass
//    public void tearDown() {
//        driver.quit();
//    }
//}
package datepicker_pkg;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DatePicker_pgm {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    @Test
    public void selectDates() {

        driver.get("https://www.agoda.com/");

        // Click ANY visible date field (most generic)
        wait.until(ExpectedConditions
                .presenceOfElementLocated(By.xpath("//div[contains(text(),'Check')]")))
                .click();

        // Future dates
        LocalDate checkIn = LocalDate.now().plusDays(3);
        LocalDate checkOut = LocalDate.now().plusDays(6);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // Select check-in
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@data-selenium-date='" + checkIn.format(formatter) + "']")))
                .click();

        // Select check-out
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@data-selenium-date='" + checkOut.format(formatter) + "']")))
                .click();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}



