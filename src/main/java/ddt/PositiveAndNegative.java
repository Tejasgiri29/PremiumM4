package ddt;
import static org.testng.Assert.fail;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.crm.testng.DwsBaseclass;

public class PositiveAndNegative extends DwsBaseclass {

    @DataProvider(name = "loginCredential")
    public Object[][] sender1() throws EncryptedDocumentException, IOException {
        FileInputStream fis = new FileInputStream("C:\\Selenium\\Multiple.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet1");
        int row = sh.getPhysicalNumberOfRows();
        int coloum = sh.getRow(0).getPhysicalNumberOfCells();
        System.out.println(row + " " + coloum);
        Object[][] obj = new Object[row - 1][coloum];
        for (int i = 1; i < row; i++) {
            for (int j = 0; j < coloum; j++) {
                obj[i - 1][j] = sh.getRow(i).getCell(j).toString();
            }
        }
        return obj;
    }

    @Test(dataProvider = "loginCredential")
    public void tc_001(String username, String password, String validity) throws InterruptedException {
        String expected_url = "https://demowebshop.tricentis.com/";
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys(username);
        driver.findElement(By.id("Password")).sendKeys(password);
        driver.findElement(By.cssSelector(".button-1.login-button")).click();
        Thread.sleep(2000);
        String actaul_url = driver.getCurrentUrl();
        if(validity.equals("valid")) {
            if(actaul_url.equals(expected_url)) {
                System.out.println("login is successfull with valid Credential And TestCase Pass");
                driver.findElement(By.className("ico-logout")).click();
            }
            else {
                SeleniumUtility.screenshotFile(driver, "tc_001 with "+validity);
                fail("login is unsuccessful with valid Credential And TestCase fail");
            }
        }
        else {
            if(actaul_url == expected_url) {
                System.out.println("Login is unsuccessful with invalid Credential And Test Pass");
            }
            else {
                SeleniumUtility.screenshotFile(driver, "tc_001 with "+validity);
            }
        }
    }
}