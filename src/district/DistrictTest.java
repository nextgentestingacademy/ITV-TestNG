package district;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import utils.DataProviderUtils;

public class DistrictTest{
	private static WebDriver driver;
	private static SoftAssert soft;
	
	@BeforeMethod()
	public static void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.district.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		soft = new SoftAssert();
	}

	@Test()
	public static void selectLocation() {
		//1. title of the page should be - District by Zomato: Movies, Events, Dining, Sports & Concerts Nearby
		//2. click on select location and validate Select Location text is Displayed
		//3. Enter Mumbai and select Mumbai. Validate if Mumbai is selected
		String actTitle = driver.getTitle();
		String expTitle = "1231212District by Zomato: Movies, Events, Dining, Sports & Concerts Nearby";
		
		Assert.assertEquals(actTitle, expTitle,"Title is not displayed correctly");
		
		WebElement imgLoc = driver.findElement(By.cssSelector("svg[width='32']"));
		imgLoc.click();
		
		boolean selectLocVisible = driver.findElement(By.xpath("//h5[text()='Select Location']")).isDisplayed();
		Assert.assertTrue(selectLocVisible,"Select Location is not displayed");		
//		soft.assertAll();
	}
	
	@AfterMethod()
	public static void tearDown() {
		driver.quit();
	}
}