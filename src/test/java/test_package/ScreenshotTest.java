package test_package;

	import java.io.IOException;

	import org.testng.annotations.Test;

	import base_package.BaseClass;
import page_package.ScreenshotPage;
	

	public class ScreenshotTest extends BaseClass {

	    @Test
	    public void takeScreenshots() throws IOException, InterruptedException {

	        ScreenshotPage screenshotPage = new ScreenshotPage(driver);

	        screenshotPage.takeScreenshot("./Screenshot1/Agoda.png");

	        screenshotPage.scrollDown(2500);

	        Thread.sleep(3000);

	        screenshotPage.takeScreenshot("./Screenshot1/Agoda2.png");

	        System.out.println("Screenshots saved successfully");
	    }
	}


