package shortcartpa;

import static org.testng.Assert.fail;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.testng.BaseWithoutConfirgratin;
import com.crm.testng.DwsBaseclass2;
import com.crm.testng.SeleniumClass;

public class ShortCart1 extends  DwsBaseclass2 { 
 
    	  @Test
    	    public void tc_009() {

    	        WebElement searchfield = driver.findElement(By.id("small-searchterms"));

    	        searchfield.sendKeys("14.1-inch", Keys.ARROW_DOWN, Keys.ENTER);

    	        driver.findElement(By.cssSelector("[value='Add to cart']")).click();

    	        driver.findElement(By.className("ico-cart")).click();

    	        List<WebElement> laptop14inch = driver.findElements(By.xpath("//a[@class='product-name' and text()='14.1-inch Laptop']"));

    	        if (laptop14inch.size() > 0) {

    	            System.out.println("Product is added successfull and TestCase pass");
    	        }
    	        else {

    	            SeleniumClass.screenShotFile(driver, "tc_009");

    	            fail("Product is not added and TestCase Fail");
    	        }
    	    }

}
