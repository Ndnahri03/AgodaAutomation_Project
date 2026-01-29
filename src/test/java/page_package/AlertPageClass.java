package page_package;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;

public class AlertPageClass {

    WebDriver driver;

    // Proper constructor
    public AlertPageClass(WebDriver driver) {
        this.driver = driver;
    }

    // Alert handling method (no return type)
    public void handleAlertIfPresent() {
        try {
            Alert alert = driver.switchTo().alert();
            alert.accept();
            System.out.println("Alert was present and accepted");
        } catch (NoAlertPresentException e) {
            System.out.println("No alert present");
        }
    }
}
