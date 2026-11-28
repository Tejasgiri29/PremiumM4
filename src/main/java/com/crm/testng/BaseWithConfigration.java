package com.crm.testng;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class BaseWithConfigration {

	public static WebDriver driver = null;
	@BeforeTest
	  public static void precondition() throws IOException {
		 //ConfigReader.loadProperties();
		String browser ="chrome";
	        //String browser = "chrome";

	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	        } else if (browser.equalsIgnoreCase("firefox")) {
	            driver = new FirefoxDriver();
	        } else if (browser.equalsIgnoreCase("edge")) {
	            driver = new EdgeDriver();
	        } else {
	            driver = new ChromeDriver();
	        }

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://demowebshop.tricentis.com/");
	    }
	  @BeforeMethod
	  public static void login() {
	        driver.findElement(By.className("ico-login")).click();
	        driver.findElement(By.id("Email")).sendKeys("shubhamlohakare25@gmail.com");
	        driver.findElement(By.id("Password")).sendKeys("123456");
	        // Fixed CSS selector: joined classes with dots (no space)
	        driver.findElement(By.cssSelector(".button-1.login-button")).click();
	    }
	  @AfterMethod
	  public static void logout() {
	        driver.findElement(By.xpath("//a[text()='Log out']")).click();
	    }
	  @AfterTest
	  public static void postcondion() {
	       
          driver.quit();
      
       }
	  
}
	  

