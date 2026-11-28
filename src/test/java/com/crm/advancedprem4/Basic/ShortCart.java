package com.crm.advancedprem4.Basic;

import static org.testng.Assert.fail;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.testng.BaseWithoutConfirgratin;
import com.crm.testng.DwsBaseclass2;
import com.crm.testng.SeleniumClass;

public class ShortCart extends  DwsBaseclass2  {  
	
    @Test
    public void tc_009() {
        
        // Fixed ID typo: 'small-searchterms'
        WebElement search = driver.findElement(By.id("small-searchterms"));
        search.sendKeys("14.1-inch Laptop",Keys.ARROW_DOWN,Keys.ENTER);;
        // Fixed CSS Selector: added closing single quote
        driver.findElement(By.cssSelector("[value='Add to cart']")).click();
        driver.findElement(By.className("ico-cart")).click();
        
        // Fixed XPath syntax: kept condition inside [...] and closed quote
        List<WebElement> laptop = driver.findElements(By.xpath("//a[@class='product-name' and text()='14.1-inch Laptop']"));
        
        if (laptop.size() > 0) {
            System.out.println("Product is added");
            
        } else {
            SeleniumClass.screenShotFile(driver, "tc_009");

            fail("Product is not added and testcase failed");
        }
        
    }
	
	
}