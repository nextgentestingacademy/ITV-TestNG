package orange;

import org.testng.annotations.*;


public class Generic extends Login{

	@BeforeSuite
	public static void beforeSuite() {
		System.out.println("Before suite");
		System.setProperty("webdriver.chrome.driver",
				"D:\\E Folder\\Softwares\\Selenium\\Driver\\chromedriver-146\\chromedriver.exe");
	}
	
	@AfterSuite
	public static void afterSuite() {
		System.out.println("After suite");
		driver.quit();
	}
}
