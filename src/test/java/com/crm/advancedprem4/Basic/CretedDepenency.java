package com.crm.advancedprem4.Basic;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CretedDepenency {
	@Test(priority = 0,timeOut = 10000,alwaysRun = true) 
	public void atlas(){   
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  driver.get("https://www.atlas.bike/");
	  driver.quit();
	  //fail("atles is not work");
  }
	@Test(priority = 1)
	public void maruti() {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  driver.get("https://www.carwale.com/maruti-suzuki-cars/alto-800/");
	  driver.quit();
  } 
	@Test(priority = 2)
	public void hero() {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  driver.get("https://www.bikewale.com/hero-bikes/splendor/");
	  driver.quit();
  } 
}
