package page_package;
	

	import org.openqa.selenium.WebDriver;

	public class AssertionPageClass {

	    WebDriver driver;

	    // Constructor
	    public AssertionPageClass(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Page method
	    public String getHomePageTitle() {
	        return driver.getTitle();
	    }
	}

