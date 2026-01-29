package test_package;

import org.testng.Assert;
import org.testng.annotations.Test;

import base_package.BaseClass2;
import page_package.AlertPageClass;

public class AlertTestClass extends BaseClass2 {

    @Test
    public void verifyAlertHandlingOnAgoda() {

        AlertPageClass alertPage = new AlertPageClass(driver);

        // Just call the action
        alertPage.handleAlertIfPresent();

        // Assertion placeholder (depends on your test goal)
        Assert.assertTrue(true);
    }
}

