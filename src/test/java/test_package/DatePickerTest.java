package test_package;

	import org.testng.annotations.Test;

import base_package.BaseClass2;

import page_package.DatePickerPage;
	

	public class DatePickerTest extends BaseClass2 {

	    @Test
	    public void verifyDateSelectionOnAgoda() {

	        DatePickerPage datePickerPage = new DatePickerPage(driver);

	        datePickerPage.closePopupIfPresent();
	        datePickerPage.openDatePicker();
	        datePickerPage.selectCheckInAndCheckOut(
	                "2026-02-10",
	                "2026-02-15"
	        );
	    }
	}


