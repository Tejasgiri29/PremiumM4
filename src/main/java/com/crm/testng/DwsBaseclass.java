package com.crm.testng;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class DwsBaseclass {
    public WebDriver driver;
    public ChromeOptions op;

    @BeforeClass
    public void precondition() {
        op = new ChromeOptions();
        op.addArguments("--incognito"); // Fixed argument syntax
        String browser = "chrome";

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver(op);
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            driver = new ChromeDriver(op);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://demowebshop.tricentis.com/");
    }

    @AfterClass
    public void postcondition() {
        if (driver != null) {
            driver.quit();
        }
    }
}


















//package com.crm.testng;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.BeforeMethod;
//
//public class DwsBaseclass {
//    public static WebDriver driver = null;
//    public static ChromeOptions op=null;
//    @BeforeClass
//    // Encapsulate the browser launch logic inside a method
//    public  void precondition() {
//    	op = new ChromeOptions();
//    	op.addArguments("--incognito--");
//        String browser = "chrome";
//
//        if (browser.equalsIgnoreCase("chrome")) {
//            driver = new ChromeDriver(op);
//        } else if (browser.equalsIgnoreCase("firefox")) {
//            driver = new FirefoxDriver();
//        } else if (browser.equalsIgnoreCase("edge")) {
//            driver = new EdgeDriver();
//        } else {
//            driver = new ChromeDriver(op);
//        }
//
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//        driver.get("https://demowebshop.tricentis.com/");
//    }
//    @BeforeMethod
//    public static void login() {
//        driver.findElement(By.className("ico-login")).click();
//        driver.findElement(By.id("Email")).sendKeys("shubhamlohakare25@gmail.com");
//        driver.findElement(By.id("Password")).sendKeys("123456");
//        // Fixed CSS selector: joined classes with dots (no space)
//        driver.findElement(By.cssSelector(".button-1.login-button")).click();
//    }
//    @AfterMethod
//    public static void logout() {
//        driver.findElement(By.xpath("//a[text()='Log out']")).click();
//    }
//    @AfterClass
//    public static void postcondion() {
//       
//            driver.quit();
//        
//    }
//}
