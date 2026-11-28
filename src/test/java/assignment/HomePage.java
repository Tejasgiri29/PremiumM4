package assignment;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import org.testng.Assert;

public class HomePage {
	@Test (priority = 0)
	public void url(){
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.quit();
		
	}
	@Test(priority = 1)
	public void register() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement registerLink = driver.findElement(By.linkText("Register"));
		Assert.assertTrue(registerLink.isDisplayed() ,"register link is not visible");
		Assert.assertEquals(registerLink.getText().trim(), "Register", "Register link text does not match.");
		driver.quit();
	}
	
	@Test(priority = 2)
	public void login() {
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        
        driver.get("https://demowebshop.tricentis.com/");
        
        WebElement loginLink = driver.findElement(By.className("ico-login"));
        Assert.assertTrue(loginLink.isDisplayed(), "Login link is not visible.");
        Assert.assertEquals(loginLink.getText().trim(), "Log in", "Login link text does not match.");
        
        driver.quit();
    }
 
	@Test(priority = 3)
	public void cart() {
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        
        driver.get("https://demowebshop.tricentis.com/");
        
        WebElement cartLink = driver.findElement(By.className("ico-cart"));
        Assert.assertTrue(cartLink.isDisplayed(), "Shopping Cart link is not visible.");
        Assert.assertTrue(cartLink.getText().contains("Shopping cart"), "Shopping cart text does not match.");
        
        driver.quit();
	}
	
	@Test(priority = 4)
	public void wishlist() {
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        
        driver.get("https://demowebshop.tricentis.com/");
        
        WebElement wishlistLink = driver.findElement(By.className("ico-wishlist"));
        Assert.assertTrue(wishlistLink.isDisplayed(), "Wishlist link is not visible.");
        Assert.assertTrue(wishlistLink.getText().contains("Wishlist"), "Wishlist text does not match.");
        
        driver.quit();
	}
	@Test(priority = 5)
	public void link() {
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 2. Open application URL
        driver.get("https://demowebshop.tricentis.com/");

        // 3. Locate the Login link in header section
        WebElement loginLink = driver.findElement(By.className("ico-login"));

        // 4. Verify that the Login link is enabled
        boolean isEnabled = loginLink.isEnabled();
        Assert.assertTrue(isEnabled, "Login link is not enabled in the header section.");

        // 5. Close the browser
        driver.quit();
	}
	

}
