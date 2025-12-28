package alert_pkg;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class Alert_program {

    @Test
    public void alertHandlingOnAgoda() {

       
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.agoda.com/");

        try {
            Alert alert = driver.switchTo().alert();
            alert.accept();
        } catch (NoAlertPresentException e) {
            System.out.println("No alert present on Agoda");
        }

        driver.quit();
    }
}





