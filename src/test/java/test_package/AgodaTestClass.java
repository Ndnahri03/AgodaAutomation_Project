//package test_package;
//
//import org.testng.annotations.Test;
//
//import base_package.BaseClass;
//import page_package.AgodaPageClass;
//import utilities.ExcelUtils;
//
//public class AgodaTestClass extends BaseClass {
//
//	@Test
//	public void datadrivenmthd() {
//		AgodaPageClass obj=new AgodaPageClass(driver);
//		
//		String xl="C:\\Users\\USER\\Downloads\\AgodaLogin.xlsx";
//		String sheet="AgodaLogin";
//		int rowCount=ExcelUtils.getRowCount1(xl,sheet);
//		
//		for(int i=1;i<=rowCount;i++) {
//			String email=ExcelUtils.getCellValString(xl,sheet,i,0);
//			System.out.println("Email---" +email);
//			
//			String pwd=ExcelUtils.getCellValString(xl,sheet,i,1);
//			System.out.println("Password---" +pwd);
//			
//			driver.get("https://www.agoda.com/account/signin.html");
//			obj.setValues(email,pwd);
//			obj.login();
//			
//			
//			String expurl="https://www.agoda.com/account/signin.html";
//			String acturl=driver.getCurrentUrl();
//			
//			if(acturl.equals(expurl)) {
//				System.out.println("login failed");
//			}
//			else {
//				System.out.println("login successful");
//			}
//		}
//	}
//}
//
//


package test_package;

import org.testng.annotations.Test;

import base_package.BaseClass;
import page_package.AgodaPageClass;
import utilities.ExcelUtils;

public class AgodaTestClass extends BaseClass {

    @Test
    public void datadrivenmthd() {

        String xl = "C:\\Users\\USER\\Downloads\\AgodaLogin.xlsx";
        String sheet = "AgodaLogin";

        int rowCount = ExcelUtils.getRowCount1(xl, sheet);

        for (int i = 1; i < rowCount; i++) {

            driver.get("https://www.agoda.com/account/signin.html");

            AgodaPageClass obj = new AgodaPageClass(driver);

            String email = ExcelUtils.getCellValString(xl, sheet, i, 0);
            String pwd = ExcelUtils.getCellValString(xl, sheet, i, 1);

            System.out.println("Email: " + email);
            System.out.println("Password: " + pwd);

            obj.setValues(email, pwd);
            obj.login();

            // Simple validation
            if (driver.getCurrentUrl().contains("signin")) {
                System.out.println("Login Failed");
            } else {
                System.out.println("Login Successful");
            }
        }
    }
}

