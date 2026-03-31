package orange;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Login {
	public static WebDriver driver;
	
	@BeforeClass
	public static void beforeClass() {
		System.out.println("Before class");
		// creating an object of Selenium WebDriver
		driver = new ChromeDriver();
	}
	
	@BeforeMethod
	public static void beforeMethod() {
		System.out.println("Before method");
		// maximize the browser window
		driver.manage().window().maximize();

		// launch the chrome browser and navigate to the application
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test(priority=4,groups={"smoke","regression"}) //this annotation denotes that the following method is an automation test case
	public static void login() {
		System.out.println("Executing login test case");
	}
	
	@Test(priority=3,groups="smoke") //this annotation denotes that the following method is an automation test case
	public static void setLocation() {
		System.out.println("Executing setLocation test case");
	}
	
	@Test(priority=3,groups="smoke") //this annotation denotes that the following method is an automation test case
	public static void searchMovie() {
		System.out.println("Executing searchMovie test case");
	}
	
	@Test(priority=1,groups="sanity",dependsOnMethods="login") //this annotation denotes that the following method is an automation test case
	public static void logout() {
		System.out.println("Executing logout test case");
	}
	
//	@AfterMethod
//	public static void afterMethod() {
//		System.out.println("After method");
//	}
//	
//	@AfterClass
//	public static void afterClass() {
//		System.out.println("After class");
////		driver.close();
//	}
}
