//package test_package;
//
//import base_package.BaseClass;
//import page_package.AgodaPageClass;
//import utilities.ExcelUtils;
//
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
//
//public class AgodaTestClass extends BaseClass {
//
//    @DataProvider(name = "loginData")
//    public Object[][] getData() throws Exception {
//        return ExcelUtils.getExcelData(
//                "C:\\Users\\USER\\Downloads\\AgodaLogin (1).xlsx",
//                "AgodaLogin"
//        );
//    }
//
//    @Test(dataProvider = "loginData")
//    public void loginTest(String email, String password) throws InterruptedException {
//
//    	AgodaPageClass login = new AgodaPageClass(driver);
//
//        login.enterEmail(email);
//        login.clickContinue();
//
//        Thread.sleep(2000); // wait for password field
//
//        login.enterPassword(password);
//        login.clickSignIn();
//
//        Thread.sleep(3000);
//    }
//}


package test_package;

import base_package.BaseClass;
import page_package.AgodaPageClass;
import utilities.ExcelUtils;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AgodaTestClass extends BaseClass {

    @DataProvider(name = "loginData")
    public Object[][] getData() throws Exception {
        return ExcelUtils.getExcelData(
                "C:\\Users\\USER\\Downloads\\AgodaLogin (1).xlsx",
                "AgodaLogin"
        );
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String email, String password) throws InterruptedException {

        // Create page object
        AgodaPageClass agodaPage = new AgodaPageClass(driver);

        // Call the login method directly
        agodaPage.login(email, password);

        // Optional: wait for login to complete or add verification
        Thread.sleep(3000);
    }
}
