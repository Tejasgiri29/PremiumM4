package com.crm.testng;

import java.io.File;

import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.TakesScreenshot;

public class SeleniumClass { 


		// TODO Auto-generated method stub
		public static void pressKey(WebDriver driver,Keys key , int count) {
			Actions act = new Actions(driver);
			for(int i = 0; i<count;i++) {
				act.keyDown(key).perform();
				try {
				Thread.sleep(3000);
				}catch(InterruptedException e) {
					e.printStackTrace();	
				}
				
			
			}
				
			
		}

	
		public static void screenShotFile(WebDriver driver , String name) {
			String dyname = JavaUtiltiy.dyDateAndTime(name);
			TakesScreenshot ts = (TakesScreenshot) driver;
			File snap = ts.getScreenshotAs(OutputType.FILE);
			File path = new File
					("./src/Resource/" + dyname + ".png");
			try {
				FileHandler.copy(snap, path);
			} catch (java.io.IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
	}

	}
