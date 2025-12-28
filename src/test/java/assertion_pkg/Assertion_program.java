package assertion_pkg;



	import org.openqa.selenium.*;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.Test;
	

	public class Assertion_program {

	    @Test
	    public void assertionOnAgoda() {

	       
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.agoda.com/");

	        Assert.assertTrue(driver.getTitle().contains("Agoda"),
	                "Agoda title validation failed");

	        driver.quit();
	    }
	}


