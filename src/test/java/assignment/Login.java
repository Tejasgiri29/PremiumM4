package assignment;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Login {
	@Test(priority = 1)
    public static void LoginPage() {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("abcd");
        driver.findElement(By.id("Password")).sendKeys("%$#@");
        driver.findElement(By.cssSelector("input[value='Log in']")).click();
        WebElement ele = driver.findElement(By.xpath("//span[@for='Email']"));
        String msg = ele.getText();
        System.out.println("Error Message: " + msg);
        driver.quit(); 
    }
    @Test(priority = 2)
    public static void LoginValid() {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("shubhamlohakare25@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.cssSelector("input[value='Log in']")).click();
        String msg = driver.findElement(By.className("account")).getText();
        System.out.println("Login Successful: " + msg);
        driver.findElement(By.className("ico-logout")).click();
        driver.quit();
    }

}
