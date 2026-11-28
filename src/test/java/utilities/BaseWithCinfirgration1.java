package utilities;

import java.io.IOException;
import java.time.Duration;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;



public class BaseWithCinfirgration1 { 

    public static WebDriver driver = null;

    @BeforeTest
    public static void precondition() throws IOException {

        ConfigReader.loadProperties();

        String browser = ConfigReader.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) {

            driver = new ChromeDriver();

        } else if (browser.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();

        } else {

            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(15));

        String url = ConfigReader.getProperty("url");

        driver.get(url);
    }

    
//    public static void login() {
//
//        String username = ConfigReader.getProperty("username");
//        String password = ConfigReader.getProperty("password");
//
//        driver.findElement(By.className("ico-login")).click();
//
//        driver.findElement(By.id("Email"))
//                .sendKeys(username);
//
//        driver.findElement(By.id("Password"))
//                .sendKeys(password);
//
//        driver.findElement(By.cssSelector(".button-1.login-button"))
//                .click();
//    }

    
//    public static void logout() {
//
//        driver.findElement(By.xpath("//a[text()='Log out']"))
//                .click();
//    }

    @AfterTest
    public static void postcondion() {

        driver.quit();
    }
}