package homepage;

import static org.testng.Assert.fail;


import org.testng.annotations.Test;

import com.crm.testng.DwsBaseclass2;
import com.crm.testng.SeleniumClass;

public class HomePage extends  DwsBaseclass2  {
	
	 @Test
	    public void tc_001() {

	        // Verify the homepage is displayed
	        String actualTitle = driver.getTitle();

	        String expectedTitle = "Demo Web Shop";

	        if (actualTitle.equals(expectedTitle)) {

	            System.out.println(
	                    "Home page is displayed successfully and TestCase pass");

	        } else {

	            SeleniumClass.screenShotFile(
	                    driver, "tc_001");

	            fail(
	                    "Home page is not displayed and TestCase Fail");
	        }
	    }
}
