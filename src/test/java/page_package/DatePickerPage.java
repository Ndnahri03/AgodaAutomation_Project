package page_package;
	
	
	import java.time.Duration;
	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

	public class DatePickerPage {

	    WebDriver driver;
	    WebDriverWait wait;

	    // ========= Locators =========
	    By closePopupBtn = By.xpath("//button[contains(@aria-label,'Close')]");
	    By datePickerBox = By.xpath("//div[@data-selenium='checkInBox']");
	    By nextMonthArrow = By.xpath("//button[@aria-label='Next Month']");

	    // ========= Constructor =========
	    public DatePickerPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    }

	    // ========= Page Actions =========

	    public void closePopupIfPresent() {
	        try {
	            WebElement popup = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(closePopupBtn));
	            popup.click();
	        } catch (Exception e) {
	            System.out.println("No popup appeared");
	        }
	    }

	    public void openDatePicker() {
	        WebElement datePicker = wait.until(
	                ExpectedConditions.elementToBeClickable(datePickerBox));
	        datePicker.click();
	    }

	    public void selectDate(String date) {

	        while (true) {
	            List<WebElement> dates = driver.findElements(
	                    By.xpath("//span[@data-selenium-date='" + date + "']"));

	            if (dates.size() > 0) {
	                dates.get(0).click();
	                break;
	            } else {
	                WebElement nextArrow = wait.until(
	                        ExpectedConditions.elementToBeClickable(nextMonthArrow));
	                nextArrow.click();
	            }
	        }
	    }

	    public void selectCheckInAndCheckOut(String checkIn, String checkOut) {
	        selectDate(checkIn);
	        selectDate(checkOut);
	    }
	}


