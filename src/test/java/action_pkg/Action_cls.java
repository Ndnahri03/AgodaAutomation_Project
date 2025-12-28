package action_pkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base_package.BaseClass;

public class Action_cls {

		ChromeDriver driver;
	    WebDriverWait wait;

	    @BeforeTest
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.get("https://www.agoda.com");
	        driver.manage().window().maximize();
	        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
	    }
	    
	    @Test
	    public void agodaActionsProject() throws Exception {

	        Actions actions = new Actions(driver);

	        // ===============================
	        // Wait for page load
	        // ===============================
	        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
	        
	     // ===============================
	        // SEARCH BOX - COPY & PASTE
	        // ===============================
	        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='search' or @type='text']")));

	        searchBox.click();
	        searchBox.sendKeys("Berlin");
	        Thread.sleep(1000);
	        
	        actions.keyDown(Keys.CONTROL)
            .sendKeys("a")
            .sendKeys("c")
            .sendKeys("v")
            .keyUp(Keys.CONTROL)
            .perform();

     // ===============================
     // RIGHT CLICK ACTION
     // ===============================
     actions.contextClick(searchBox).perform();
     Thread.sleep(2000);
     
     // ===============================
     // HOVER ACTION
     // ===============================
     WebElement pageBody = driver.findElement(By.tagName("body"));
     actions.moveToElement(pageBody).perform();
     Thread.sleep(2000);
 }

	    
	    

	        
	}
