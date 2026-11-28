package ddt;

import static org.testng.Assert.fail;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.crm.testng.DwsBaseclass;
import com.crm.testng.SeleniumClass;

public class SameButDifferent extends DwsBaseclass {

    @DataProvider(name = "products")
    public Object[][] sender() throws EncryptedDocumentException, IOException {
        // Updated to populate array directly from DataProvider or Excel
        return new Object[][] {
            {"computer"},
            {"laptop"},
            {"gift card"}
        };
    } 

    @DataProvider(name = "loginC")
    public Object[][] login() {
        return new Object[][] {
            {"shubhamlohakare25@gmail.com", "123456"},
            {"shubhamlohakare25@gmail.com", "123456"}
        };
    }
    
    @Test(dataProvider = "products")
    public void singleData(String product) throws InterruptedException {
        driver.findElement(By.id("small-searchterms")).clear();
        driver.findElement(By.id("small-searchterms")).sendKeys(product, Keys.ENTER);
        Thread.sleep(2000);
        
        List<WebElement> availableProduct = driver.findElements(By.cssSelector("div[class='product-item']"));
        if (!availableProduct.isEmpty()) {
            Reporter.log(product + " product is available", true);
        } else {
            SeleniumClass.screenShotFile(driver, "singleData");
            fail(product + " product is unavailable");
        }
    }

    @Test(dataProvider = "loginC") 
    public void multiple(String username, String password) throws InterruptedException {
        String expected = "https://demowebshop.tricentis.com/";
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys(username);
        driver.findElement(By.id("Password")).sendKeys(password);
        driver.findElement(By.cssSelector(".button-1.login-button")).click();
        Thread.sleep(2000);
        
        String actualUrl = driver.getCurrentUrl();
        if (actualUrl.equals(expected)) {
            driver.findElement(By.className("ico-logout")).click();
            Reporter.log("Login successful", true);
        } else {
            SeleniumClass.screenShotFile(driver, "multiple");
            fail("Login is unsuccessful");
        }
    }
}
















//package ddt;
//
//import static org.testng.Assert.fail;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.util.List;
//
//import org.apache.poi.EncryptedDocumentException;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.ss.usermodel.WorkbookFactory;
//import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebElement;
//import org.testng.Reporter;
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
//
//import com.crm.testng.DwsBaseclass2;
//import com.crm.testng.SeleniumClass;
//
//public class SameButDifferent extends  DwsBaseclass2   {
//	@DataProvider(name = "products")
//	public Object[][] sender() throws EncryptedDocumentException, IOException {
//		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\dwsProducts.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("Sheet1");
//		Object[][] obj = new Object[3][1];  
//		obj[0][0]="computer";
//		obj[1][0]="laptop";
//		obj[2][0]="gift card";
//		return obj ;
//		
//	} 
//	@DataProvider(name = "loginC")
//	public Object[][] login(){
//		Object[][] obj = new Object[2][2];  
//		obj[0][0]="shubhamlohakare25@gmail.com";
//		obj[0][1]="123456";
//		
//		
//		obj[1][0]="shubhamlohakare25@gmail.com";
//		obj[1][1]="123456";
//		return obj ;
//	}
//	
//	@Test(dataProvider ="products",enabled = true)
//	public void singleData(String product) throws InterruptedException {
//	driver.findElement(By.id("small-searchterms")).sendKeys(product,Keys.ENTER);
//	Thread.sleep(2000);
//	List<WebElement> avaliableProduct = driver.findElements(By.cssSelector(
//			"div[class='product-item']"));
//	if(avaliableProduct.size()>0) {
//		Reporter.log(product+"product is avaliable");
//	}
//	else {
//		SeleniumClass.screenShotFile(driver, "singleDta");
//		fail(product + "product is unavaliable");
//	}
//	
//	}
//	@Test(dataProvider = "loginC") 
//	public void multiple(String username , String password) throws InterruptedException {
//		 String expected = "https://demowebshop.tricentis.com/";
//		 driver.findElement(By.className("ico-login")).click();
//		 driver.findElement(By.id("Email")).sendKeys(username);
//		 driver.findElement(By.id("Password")).sendKeys(password);
//		 driver.findElement(By.cssSelector(".button-1.login-button")).click();
//		 Thread.sleep(2000);
//		 String acutalurl = driver.getCurrentUrl();
//		 if(acutalurl.equals(expected)) {
//			 driver.findElement(By.className("ico-logout")).click();
//			 Reporter.log("login successful");
//			 System.out.println("login successful");
//		 }
//		 else {
//			 SeleniumClass.screenShotFile(driver, "multiple");
//			 fail("login is unsucesful");
//			 System.out.println("login is unsucesful");
//		 }
//				   
//	}
//
//}