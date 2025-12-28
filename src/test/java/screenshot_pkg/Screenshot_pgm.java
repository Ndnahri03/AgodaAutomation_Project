package screenshot_pkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Screenshot_pgm {
	
ChromeDriver driver;
	
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.agoda.com");
		driver.manage().window().maximize();
	}
	
	@Test
	public void scrnshotmtd() throws IOException, InterruptedException {
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("./Screenshot1/Agoda.png"));
		
		System.out.println("Screenshot saved successfully");
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("scrollBy(0,2500)");
		
		Thread.sleep(3000);
		
		File s3=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s3, new File("./Screenshot1/Agoda2.png"));
		
		System.out.println("WebElement Screenshot saved successfully");
	}
		

}
