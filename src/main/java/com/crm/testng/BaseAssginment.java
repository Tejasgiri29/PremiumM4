package com.crm.testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseAssginment {
	public static WebDriver driver = null ;
	public static  WebDriverWait wait ;
	 public static void precondition() {
	        String browser = "chrome";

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
	         wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        driver.get("https://www.easemytrip.com/");
	    }
	 public static void login() {
		 wait.until(ExpectedConditions.elementToBeClickable(
	                By.id("divSignInPnl")
	        )).click();
		 
	 }
	 public static void postcondition() {

	        driver.quit();
	    }
	 public static void logout() {

		    // Click profile / account menu
		    driver.findElement(By.id("divSignInPnl")).click();

		    // Click Log Out
		    driver.findElement(By.xpath("//*[normalize-space()='Log Out']")).click();
		}

}
