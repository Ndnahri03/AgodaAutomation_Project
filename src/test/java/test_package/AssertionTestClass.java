package test_package;

	import org.testng.Assert;
	import org.testng.annotations.Test;

	
import base_package.BaseClass2;
import page_package.AssertionPageClass;
	

	public class AssertionTestClass extends BaseClass2 {

	    @Test
	    public void verifyAgodaHomePageTitle() {

	    	AssertionPageClass  homePage = new AssertionPageClass(driver);

	        String actualTitle = homePage.getHomePageTitle();

	        Assert.assertTrue(
	                actualTitle.contains("Agoda"),
	                "Agoda title validation failed"
	        );
	    }
	}



