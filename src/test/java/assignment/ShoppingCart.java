package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ShoppingCart {

    @Test(priority = 3)
    public static void productAdded() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("shubhamlohakare25@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.cssSelector("input[value='Log in']")).click();
        driver.findElement(By.id("small-searchterms")).sendKeys("14.1-inch Laptop");
        driver.findElement(By.cssSelector("input[value='Search']")).click();
        driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
        driver.findElement(By.className("ico-cart")).click();
        System.out.println("14.1-inch Laptop added to Shopping Cart");
        driver.findElement(By.className("ico-logout")).click();
        driver.close();
    }

    @Test(priority = 4)
    public static void RemoveLaptop() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("shubhamlohakare25@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.cssSelector("input[value='Log in']")).click();
        driver.findElement(By.id("small-searchterms")).sendKeys("14.1-inch Laptop"); 
        driver.findElement(By.cssSelector("input[value='Search']")).click();
        driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
        driver.findElement(By.className("ico-cart")).click();
        driver.findElement(By.name("removefromcart")).click();
        driver.findElement(By.name("updatecart")).click();
        System.out.println("14.1-inch Laptop removed from Shopping Cart");
        driver.findElement(By.className("ico-logout")).click();
        driver.close();
    }
}