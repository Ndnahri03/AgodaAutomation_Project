//package page_package;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//
//public class AgodaPageClass {
//
//    WebDriver driver;
//
//    public AgodaPageClass(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    // Locators
////    private By emailField = By.id("username");
// // input type email
//    By emailField = By.cssSelector("input[type='email']");
//
//    By continueBtn = By.id("login-submit-button");
//    By passwordField = By.id("password");
//    By signInBtn = By.id("login-submit-button");
//
//    // Actions
//    public void enterEmail(String email) {
//        driver.findElement(emailField).sendKeys(email);
//    }
//
//    public void clickContinue() {
//        driver.findElement(continueBtn).click();
//    }
//
//    public void enterPassword(String password) {
//        driver.findElement(passwordField).sendKeys(password);
//    }
//
//    public void clickSignIn() {
//        driver.findElement(signInBtn).click();
//    }
//}


package page_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AgodaPageClass {
    WebDriver driver;
    WebDriverWait wait;

    public AgodaPageClass(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // increased wait
    }

    public void login(String email, String password) {
    	
    	try {
        // 1. Wait for email field (using XPath or id/name)
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"email\"]")));
        		
        emailInput.sendKeys(email);

        // 2. Click Continue button
        WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div/div/div/div/div[8]/button")));
        continueBtn.click();

        // 3. Wait for "Use password" button to appear and click it
        WebElement usePasswordBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div/div[2]/div/div/button[2]")));
        usePasswordBtn.click();

        // 4. Wait for password field and enter password
        WebElement passwordInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"password\"]")));
        passwordInput.sendKeys(password);

        // 5. Click login/submit button
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div/div/div/div[2]/div/div[2]/form/div[1]/div[3]/button/div")));
        loginBtn.click();
        
    	} catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("Timeout: Element not found. Login failed.");
            e.printStackTrace();
        }
    }
}


//package page_package;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.TimeoutException;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//
//import java.time.Duration;
//
//public class AgodaPageClass {
//
//    WebDriver driver;
//    WebDriverWait wait;
//
//    // ---------- Locators (BEST PRACTICE) ----------
//    By emailField = By.id("email");
//    By continueButton = By.xpath("//button[.//span or text()[contains(.,'Continue')]]");
//    By usePasswordButton = By.xpath("//button[contains(.,'Use password')]");
//    By passwordField = By.id("password");
//    By loginButton = By.xpath("//button[@type='submit']");
//
//    // ---------- Constructor ----------
//    public AgodaPageClass(WebDriver driver) {
//        this.driver = driver;
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//    }
//
//    // ---------- Login Method ----------
//    public void login(String email, String password) {
//
//        try {
//            // Wait for email field
//            WebElement emailInput = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(emailField)
//            );
//            emailInput.clear();
//            emailInput.sendKeys(email);
//
//            // Click Continue
//            WebElement continueBtn = wait.until(
//                    ExpectedConditions.elementToBeClickable(continueButton)
//            );
//            continueBtn.click();
//
//            // Click "Use password"
//            WebElement usePasswordBtn = wait.until(
//                    ExpectedConditions.elementToBeClickable(usePasswordButton)
//            );
//            usePasswordBtn.click();
//
//            // Enter password
//            WebElement passwordInput = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(passwordField)
//            );
//            passwordInput.clear();
//            passwordInput.sendKeys(password);
//
//            // Click Login
//            WebElement loginBtn = wait.until(
//                    ExpectedConditions.elementToBeClickable(loginButton)
//            );
//            loginBtn.click();
//
//            System.out.println("Login attempted for user: " + email);
//
//        } catch (TimeoutException e) {
//            // ❗ THIS IS THE CRITICAL FIX
//            Assert.fail("Login failed: Required element not found or page too slow", e);
//        }
//    }
//}


