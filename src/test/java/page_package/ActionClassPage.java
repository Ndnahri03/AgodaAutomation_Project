package page_package;

	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

	public class ActionClassPage {

	    WebDriver driver;
	    WebDriverWait wait;
	    Actions actions;

	    // ========= Locators =========
	    By searchBox = By.xpath("//input[@type='search' or @type='text']");
	    By pageBody = By.tagName("body");

	    // ========= Constructor =========
	    public ActionClassPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
	        this.actions = new Actions(driver);
	    }

	    // ========= Page Actions =========

	    public void waitForPageLoad() {
	        wait.until(ExpectedConditions.presenceOfElementLocated(pageBody));
	    }

	    public void searchCityWithCopyPaste(String city) throws InterruptedException {
	        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
	        search.click();
	        search.sendKeys(city);
	        Thread.sleep(1000);

	        actions.keyDown(Keys.CONTROL)
	               .sendKeys("a")
	               .sendKeys("c")
	               .sendKeys("v")
	               .keyUp(Keys.CONTROL)
	               .perform();
	    }

	    public void rightClickOnSearchBox() {
	        WebElement search = driver.findElement(searchBox);
	        actions.contextClick(search).perform();
	    }

	    public void hoverOnPage() {
	        WebElement body = driver.findElement(pageBody);
	        actions.moveToElement(body).perform();
	    }
	}



