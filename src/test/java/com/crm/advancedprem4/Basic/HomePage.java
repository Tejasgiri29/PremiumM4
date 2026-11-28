package com.crm.advancedprem4.Basic;

import static org.testng.Assert.fail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.testng.BaseWithoutConfirgratin;
import com.crm.testng.DwsBaseclass2;
import com.crm.testng.SeleniumClass;

public class HomePage extends BaseWithoutConfirgratin {
	@Test
	public void tc_003() {
		precondition();
		login();
		WebElement login = driver.findElement(By.className("ico-login"));
		if(login.isDisplayed()) {
			System.out.println("login link is visible and test case is pass");
		}
		else {
			SeleniumClass.screenShotFile(driver, "tc_003");
			postcondion();
			fail("login link is not visible and test case is fail");
		}
		postcondion();
	}
}
