package listeners;

import java.io.File;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;

import com.crm.testng.DwsBaseclass;

public class TakesScreenshotsWithListeners {
	
	
	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getMethod().getMethodName();
		WebDriver driver = DwsBaseclass.driver;
		try {
			Thread.sleep(1000);
		} catch () {
			e.printStackTrace();
		}
		System.out.println("onTestFailure");
		TakesScreenshot ts = (TakesScreenshot) driver;
		String date = LocalDateTime.now().toString().replaceAll(":", "-");
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File(".\\src\\test\\resorces\\TestCases"+date+".png");
		try {
			FileHandler.copy(from, to);
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("onTestSuccess");
	}
}
