package page_package;

	import java.io.File;
	import java.io.IOException;

	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.io.FileHandler;

	public class ScreenshotPage {

	    WebDriver driver;

	    public ScreenshotPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Method to take screenshot
	    public void takeScreenshot(String filePath) throws IOException {
	        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        FileHandler.copy(src, new File(filePath));
	    }

	    // Scroll using JavaScript
	    public void scrollDown(int pixels) {
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("scrollBy(0," + pixels + ")");
	    }
	}


