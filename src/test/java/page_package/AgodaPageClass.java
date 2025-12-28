//package page_package;
//
//
//import java.time.Duration;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class AgodaPageClass {
//
//    WebDriver driver;
//    WebDriverWait wait;
//
//    // Locate elements
////    @FindBy(name = "email")
//    @FindBy(xpath = "//input[@type='email']")
//
//    WebElement emailField;
//
//    @FindBy(name = "password")
//    WebElement passwordField;
//
//    @FindBy(id = "signIn")
//    WebElement signInButton;
//
//    // Constructor
//    public AgodaPageClass(WebDriver driver) {
//        this.driver = driver;
//        PageFactory.initElements(driver, this);
//        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//    }
//
//    // Set values
//    public void setValues(String email, String password) {
//        emailField.sendKeys(email);
//        passwordField.sendKeys(password);
//    }
//
//    // Click login
//    public void login() {
//        signInButton.click();
//    }
//}
//
//
//
//
//
//
package page_package;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AgodaPageClass {

    WebDriver driver;
    WebDriverWait wait;

    // Web elements
    @FindBy(xpath = "//input[@type='email']")
    WebElement emailField;

    @FindBy(name = "password")
    WebElement passwordField;

    @FindBy(id = "signIn")
    WebElement signInButton;

    // Constructor
    public AgodaPageClass(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Set email and password
    public void setValues(String email, String password) {
        wait.until(ExpectedConditions.visibilityOf(emailField)).clear();
        emailField.sendKeys(email);

        wait.until(ExpectedConditions.visibilityOf(passwordField)).clear();
        passwordField.sendKeys(password);
    }

    // Click login button
    public void login() {
        wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
    }
}

