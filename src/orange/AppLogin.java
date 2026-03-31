package orange;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import utils.DataProviderUtils;

public class AppLogin {
	private static WebDriver driver;
	
	@BeforeMethod()
	public static void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Parameters({"username","password"})
	@Test(invocationCount=2)
	public static void loginWithParameter(String uid, String pwd) {
		WebElement edtUsername = driver.findElement(By.name("username"));
		WebElement edtPassword = driver.findElement(By.name("password"));
		WebElement btnLogin = driver.findElement(By.cssSelector("[type='submit']"));
		edtUsername.sendKeys(uid); //Admin
		edtPassword.sendKeys(pwd); //admin123
		btnLogin.click(); 
	}
	
	@Test(enabled=false,dataProvider = "loginData",dataProviderClass = DataProviderUtils.class,timeOut=1000)
	public static void login(String uid, String pwd) {
		WebElement edtUsername = driver.findElement(By.name("username"));
		WebElement edtPassword = driver.findElement(By.name("password"));
		WebElement btnLogin = driver.findElement(By.cssSelector("[type='submit']"));
		System.out.println("Username: " + uid + " Password: " + pwd);
		edtUsername.sendKeys(uid); //Admin
		edtPassword.sendKeys(pwd); //admin123
		btnLogin.click(); 
	}
	
	@AfterMethod()
	public static void tearDown() {
		driver.quit();
	}

}
