//package page_package;
//
//	import org.openqa.selenium.By;
//	import org.openqa.selenium.WebDriver;
//	import org.openqa.selenium.WebElement;
//	import org.openqa.selenium.support.ui.ExpectedConditions;
//	import org.openqa.selenium.support.ui.WebDriverWait;
//
//	import java.time.Duration;
//
//	public class RadiobtnPage {
//
//	    WebDriver driver;
//	    WebDriverWait wait;
//
//	    By destinationInput = By.id("autoCompleteInput");
//	    By searchBtn = By.xpath("//button[@data-element-name='search-button']");
//
//	    public RadiobtnPage(WebDriver driver) {
//	        this.driver = driver;
//	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//	    }
//
//	    public void enterDestination(String city) {
//	        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(destinationInput));
//	        searchBox.sendKeys(city);
//	    }
//
//	    public void clickSearch() {
//	        wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
//	    }
//	}




package page_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RadiobtnPage {

    WebDriver driver;
    WebDriverWait wait;

    By destinationInput = By.id("autoCompleteInput");
    By searchBtn = By.xpath("//button[@data-element-name='search-button']");

    public RadiobtnPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void enterDestination(String city) {
        WebElement searchBox =
                wait.until(ExpectedConditions.elementToBeClickable(destinationInput));
        searchBox.click();
        searchBox.clear();
        searchBox.sendKeys(city);
    }

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
    }
}

