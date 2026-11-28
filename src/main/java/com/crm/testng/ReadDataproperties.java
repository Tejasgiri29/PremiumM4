package com.crm.testng;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.crm.fileutility.FileUtility;

public class ReadDataproperties {
	public static WebDriver driver = null; 
	  public static ChromeOptions op=null;
	@Test(enabled=false)
public void fromProperties() throws IOException {
		// crete object of properties
	Properties prop = new Properties();
	// crete
	FileInputStream file = new FileInputStream("C:\\Users\\SHUBHAM LOHAKARE\\eclipse-workspace\\com.crm.advancedprem4\\src\\test\\java\\com\\crm\\advancedprem4\\Basic\\filename.properties");
	prop.load(file);
	String browser = FileUtility.fromProperties("browser");
	String url = FileUtility.fromProperties("url");
	String username =FileUtility.fromProperties("username");
	String password =FileUtility.fromProperties("password");
	
	
	//testScript
	op = new ChromeOptions();
	op.addArguments("--incognito");
    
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
      driver.get(url);
      driver.findElement(By.className("ico-login")).click();
      driver.findElement(By.id("Email")).sendKeys(username);
      driver.findElement(By.id("Password")).sendKeys(password);
      // Fixed CSS selector: joined classes with dots (no space)
      driver.findElement(By.cssSelector(".button-1.login-button")).click(); 
      
     
      }
	


	@Test
	public void singleExcelData() throws EncryptedDocumentException, IOException {
		 FileUtility.singleDataFromExcel("Sheet1", 0, 0);
	      String[][] data = FileUtility.multipleDataFromExcel("Sheet1", 0);
	      for(int i = 0; i<data.length;i++) {
	    	  	for(int j =0; j<data[i].length;j++) {
	    	  		System.out.println(data[i][j]);
	    	  	}
	      }
	      
	    FileInputStream fis = new FileInputStream("D:\\Premium Batch\\Selenium\\dwslogin.xlsx");
	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sh = wb.getSheet("Sheet1");
	    String email1 = sh.getRow(0).getCell(0).toString();
	    String pass2 = sh.getRow(0).getCell(1).toString();
	    System.out.println(email1);
	    System.out.println(pass2);
	}
	

//	@Test
//	public void multipleExcelData() throws EncryptedDocumentException, IOException {
//	    FileInputStream fis = new FileInputStream("D:\\Premium Batch\\Selenium\\dwslogin.xlsx");
//	    Workbook wb = WorkbookFactory.create(fis);
//	    Sheet sh = wb.getSheet("Sheet1");
//	    int row = sh.getPhysicalNumberOfRows();
//	    int column = sh.getRow(0).getPhysicalNumberOfCells();
//	    System.out.println("row size :"+row);
//	    System.out.println("column size :"+column);
//	    String[][] str = new String[2][2];
//	    for (int i = 0; i < 2; i++) {
//	    		for (int j = 0; j < 2; j++) {
//	    			str[i][j] = sh.getRow(i).getCell(j).toString();
//	    		}
//	    }
//	    // read multiple data from str
//	    for (int i = 0; i < 2; i++) {
//	    		for (int j = 0; j < 2; j++) {
//	    			System.out.println(str[i][j]);
//	    		}
//	    }
//	    // read single data from str
//	    System.out.println(str[0][0]);
//	    System.out.println(str[0][1]);
//	    System.out.println(str[1][0]);
//	    System.out.println(str[1][1]);
//	}
	
	
	
}


