package assignment;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import utilities.BaseWithCinfirgration1;
import utilities.ConfigReader;
  

public class QspiderDemoApp extends BaseWithCinfirgration1  {
	@Test
	public void webElement() {
		String name = ConfigReader.getProperty("name");
		String email = ConfigReader.getProperty("email");
		String password = ConfigReader.getProperty("password");  
		
		driver.findElement(By.xpath("//input[@placeholder='Enter your name']"))
        .sendKeys(name);

        driver.findElement(By.xpath("//input[@placeholder='Enter Your Email']"))
        .sendKeys(email);

        driver.findElement(By.xpath("//input[@placeholder='Enter your password']"))
        .sendKeys(password);
        
        driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
         }
	
}


