package test_package;

import org.testng.annotations.Test;

import base_package.BaseClass2;
import page_package.DropDownPage;

public class DropDownTest extends BaseClass2 {

	    @Test
	    public void verifyDestinationDropdownSelection() {

	        DropDownPage dropdownPage = new DropDownPage(driver);

	        dropdownPage.closePopupIfPresent();
	        dropdownPage.selectDestination("Chennai");
	    }
	}


