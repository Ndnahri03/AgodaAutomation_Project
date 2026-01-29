//package datepicker_pkg;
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
//public class DatePicker_pgm {
//
//    WebDriver driver;
//    WebDriverWait wait;
//
//    @BeforeClass
//    public void setup() {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//    }
//
//    @Test
//    public void selectDates() {
//
//        driver.get("https://www.agoda.com");
//        
//         {
//
//
//
//        // ✅ Open date picker correctly
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//div[@data-selenium='checkInBox']")))
//                .click();
//
//        // Future dates
//        LocalDate checkIn = LocalDate.now().plusDays(3);
//        LocalDate checkOut = LocalDate.now().plusDays(6);
//
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//        DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("MMMM yyyy");
//
//        String expectedMonth = checkIn.format(monthFormatter);
//
//        // ✅ Navigate to required month
//        while (true) {
//            WebElement monthYear = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(
//                            By.xpath("(//div[@class='DayPicker-Caption'])[1]")));
//
//            if (monthYear.getText().equalsIgnoreCase(expectedMonth)) {
//                break;
//            }
//
//            driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
//        }
//
//        // ✅ Select check-in date
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//span[@data-selenium-date='" + checkIn.format(formatter) + "']")))
//                .click();
//
//        // ✅ Select check-out date
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//span[@data-selenium-date='" + checkOut.format(formatter) + "']")))
//                .click();
//    }
//
//    @AfterClass
//    public void tearDown() {
//        driver.quit();
//    }
//}


//package datepicker_pkg;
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
//public class DatePicker_pgm {
//
//    WebDriver driver;
//    WebDriverWait wait;
//
//    @BeforeClass
//    public void setup() {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//    }
//
//    @Test
//    public void selectDates() {
//
//        driver.get("https://www.agoda.com/");
//
//        // Open date picker
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//div[@data-selenium='checkInBox']"))).click();
//
//        LocalDate checkIn = LocalDate.now().plusDays(3);
//        LocalDate checkOut = LocalDate.now().plusDays(6);
//
//        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//        DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("MMMM yyyy");
//
//        String expectedMonth = checkIn.format(monthFormatter);
//
//        // Navigate to expected month
//        while (true) {
//            WebElement monthYear = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(
//                            By.xpath("(//div[contains(@class,'DayPicker-Caption')])[1]")));
//
//            if (monthYear.getText().equalsIgnoreCase(expectedMonth)) {
//                break;
//            }
//
//            wait.until(ExpectedConditions.elementToBeClickable(
//                    By.xpath("//button[@aria-label='Next month']"))).click();
//        }
//
//        // Select check-in date
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//button[@data-selenium-date='" + checkIn.format(dateFormatter) + "']")))
//                .click();
//
//        // Select check-out date
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//button[@data-selenium-date='" + checkOut.format(dateFormatter) + "']")))
//                .click();
//    }

//    @AfterClass
//    public void tearDown() {
//        driver.quit();
//    }
//}






//package datepicker_pkg;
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
//public class DatePicker_pgm {
//
//    WebDriver driver;
//    WebDriverWait wait;
//
//    @BeforeClass
//    public void setup() {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//    }
//
//    @Test
//    public void selectDates() {
//
//        driver.get("https://www.agoda.com/");
//
//        // ❗ Close cookie popup if present
//        try {
//            wait.until(ExpectedConditions.elementToBeClickable(
//                    By.xpath("//button[contains(text(),'Accept')]"))).click();
//        } catch (Exception e) {
//            // ignore if not shown
//        }
//
//        // Open date picker
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//div[@data-selenium='checkInBox']"))).click();
//
//        LocalDate checkIn = LocalDate.now().plusDays(3);
//        LocalDate checkOut = LocalDate.now().plusDays(6);
//
//        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//        DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("MMMM yyyy");
//
//        String expectedMonth = checkIn.format(monthFormatter);
//
//        // Navigate month safely
//        while (true) {
//
//            WebElement monthYear = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(
//                            By.xpath("(//div[contains(@class,'DayPicker-Caption')])[1]")));
//
//            if (monthYear.getText().equals(expectedMonth)) {
//                break;
//            }
//
//            wait.until(ExpectedConditions.elementToBeClickable(
//                    By.xpath("//button[@aria-label='Next month']"))).click();
//        }
//
//        // Select check-in date
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//button[@data-selenium-date='" + checkIn.format(dateFormatter) + "']")))
//                .click();
//
//        // Select check-out date
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//button[@data-selenium-date='" + checkOut.format(dateFormatter) + "']")))
//                .click();
//    }
//
//    @AfterClass
//    public void tearDown() {
//        driver.quit();
//    }
//}



package datepicker_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class DatePicker_pgm {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get("https://www.agoda.com/");
    }

    @Test
    public void selectDateFromAgodaDatePicker() throws InterruptedException {

        // Close popup if it appears
        try {
            WebElement popup = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//button[contains(@aria-label,'Close')]")));
            popup.click();
        } catch (Exception e) {
            System.out.println("No popup appeared");
        }

        // Click on date picker
        WebElement datePicker = wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("//div[@data-selenium='checkInBox']")));
        datePicker.click();

        String checkInDate = "2026-02-10";
        String checkOutDate = "2026-02-15";

        selectDate(checkInDate);
        selectDate(checkOutDate);
    }

    public void selectDate(String date) {

        while (true) {
            List<WebElement> dates = driver.findElements(
                    By.xpath("//span[@data-selenium-date='" + date + "']"));

            if (dates.size() > 0) {
                dates.get(0).click();
                break;
            } else {
                // Click next month arrow
                WebElement nextArrow = wait.until(ExpectedConditions
                        .elementToBeClickable(By.xpath("//button[@aria-label='Next Month']")));
                nextArrow.click();
            }
        }
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}







