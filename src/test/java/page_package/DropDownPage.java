package page_package;

	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.TimeoutException;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

	public class DropDownPage {

	    WebDriver driver;
	    WebDriverWait wait;

	    // ========= Locators =========
	    By closePopupBtn = By.xpath("//button[@aria-label='Close']");
	    By destinationInput = By.xpath("//input[@aria-label='Enter a destination or property']");
	    By firstSuggestion = By.xpath("//li[@data-element-name='search-item']");

	    // ========= Constructor =========
	    public DropDownPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    }

	    // ========= Page Actions =========

	    public void closePopupIfPresent() {
	        try {
	            wait.until(ExpectedConditions.elementToBeClickable(closePopupBtn)).click();
	        } catch (TimeoutException e) {
	            System.out.println("Popup not displayed");
	        }
	    }

	    public void selectDestination(String city) {
	        try {
	            WebElement destination = wait.until(
	                    ExpectedConditions.elementToBeClickable(destinationInput));
	            destination.click();
	            destination.sendKeys(city);

	            WebElement firstOption = wait.until(
	                    ExpectedConditions.elementToBeClickable(firstSuggestion));
	            firstOption.click();

	            System.out.println("Destination selected from dropdown");

	        } catch (TimeoutException e) {
	            System.out.println("Element not found within the wait time: " + e.getMessage());
	        }
	    }
	}


