package AssertionMethods;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAndSoft {
	@Test
	public void hard() throws InterruptedException {
		WebDriver driver = null;
		// assertNull
		assertNull(driver, "driver has data");
		System.out.println("driver has null");
		// assertEquals
		String name1 = "JAVA", name2 = "JAVA";
		System.out.println("Equals Methods");
		assertEquals(name1, name2);
		System.out.println("Both are equal");
		// assertNotEquals
//		String NotExpected_url = "https://demowebshop.tricentis.com/";
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(2000);
//		String actual_url = driver.getCurrentUrl();
//		assertNotEquals(actual_url, NotExpected_url, "assertion fails due to data miss match");
//		System.out.println("I am in dws home page");
		
		// assertTrue and false
		WebElement good = driver.findElement(By.id("pollanswers-2"));
		//positive test cases using assert true
		assertTrue(!(good.isSelected()), "good is selected");
		System.out.println("good is not selected");
		good.click();
		assertTrue(good.isSelected(), "good is not selected");
		System.out.println("good is selected");
		driver.navigate().refresh();
		good = driver.findElement(By.id("pollanswers-2"));
		// negative test case using assertFalse
		assertFalse(good.isSelected(), "good is selected");
		System.out.println("good is not selected using assertFalse");
		good.click();
		Thread.sleep(2000);
		assertFalse(!(good.isSelected()), "good is not selected");
		System.out.println("good is selected using AssertFalse");
		
		// assertNotNull
		assertNotNull(driver, "driver has null");
		System.out.println("driver has data");
	}
	
	@Test
	public void soft() throws InterruptedException {
		SoftAssert ref = new SoftAssert();
		//assertEquals
		// assertEquals
				String name1 = "JAVA", name2 = "Selenium";
				ref.assertEquals(name1, name2);
				System.out.println("Both are equal");
				// assertNotEquals
				String NotExpected_url = "https://demowebshop.tricentis.com/";
				WebDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.get("https://demowebshop.tricentis.com/");
				Thread.sleep(2000);
				String actual_url = driver.getCurrentUrl();
				ref.assertNotEquals(actual_url, NotExpected_url, "assertion fails due to data miss match");
				System.out.println("I am in dws home page");
				ref.assertAll();
	}
}
