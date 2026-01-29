package test_package;

	import org.testng.annotations.Test;

	
import base_package.BaseClass2;
import page_package.ActionClassPage;
	

	public class ActionClassTest extends BaseClass2 {

	    @Test
	    public void verifyAgodaActions() throws Exception {

	        ActionClassPage homePage = new ActionClassPage(driver);

	        homePage.waitForPageLoad();
	        homePage.searchCityWithCopyPaste("Berlin");
	        homePage.rightClickOnSearchBox();
	        Thread.sleep(2000);
	        homePage.hoverOnPage();
	        Thread.sleep(2000);
	    }
	}



