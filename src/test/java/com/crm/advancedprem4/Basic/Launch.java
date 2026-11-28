package com.crm.advancedprem4.Basic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Launch {
	@Test(priority = -1) 
	public void MI(){   
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  driver.get("https://www.mumbaiindians.com/");
	  driver.quit();
  }
	@Test(priority = -2)
	public void main1() {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  driver.get("https://www.cricbuzz.com/");
	  driver.quit();
  } 
	@Test(priority = -3,enabled = false)
	public void hotstar() {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  driver.get("https://www.hotstar.com/in/onboarding/profile?ref=%2Fin");
	  driver.quit();
  } 
	
}
