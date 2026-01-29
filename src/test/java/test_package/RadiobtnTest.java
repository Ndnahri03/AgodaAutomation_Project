//package test_package;
//
//	
//import page_package.RadiobtnPage;
//
//import org.testng.annotations.Test;
//
//import base_package.BaseClass2;
//	
//	
//
//	public class RadiobtnTest extends BaseClass2 {
//
//	    @Test
//	    public void verifyFreeCancellationCheckbox() throws InterruptedException {
//
//	        RadiobtnPage searchPage = new RadiobtnPage (driver);
//	        
//	        searchPage.enterDestination("Paris");
//	        searchPage.clickSearch();
//
//	       // resultsPage.waitForResultsToLoad();
//	      //  resultsPage.selectFreeCancellationCheckbox();

//	        Thread.sleep(5000); // optional, only for demo purposes
//	    }
//	}

//
//
//
//

package test_package;


import page_package.RadiobtnPage;
import org.testng.annotations.Test;

import base_package.BaseClass2;

public class RadiobtnTest extends BaseClass2 {

    @Test
    public void verifyFreeCancellationCheckbox() {

        RadiobtnPage searchPage = new RadiobtnPage(driver);

        searchPage.enterDestination("Paris");
        searchPage.clickSearch();

        // further validations go here
    }
}


