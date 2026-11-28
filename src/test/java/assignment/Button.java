package assignment;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import utilities.BaseWithCinfirgration1;

public class Button extends BaseWithCinfirgration1 {

    @Test
    public void button() {

        driver.get("https://demoapps.qspiders.com/ui/button");

        driver.findElement(By.xpath("//button[@id='btn']")).click();
    }
}