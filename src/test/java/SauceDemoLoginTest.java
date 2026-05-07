import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



public class SauceDemoLoginTest {
	WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
	    // 1. Tell Java to use Chrome
	    driver = new ChromeDriver();
	    
	    // 2. Make the window big
	    driver.manage().window().maximize();
	    
	    // 3. Go to the website
	    driver.get("https://www.saucedemo.com/");
	}
	
	@Test
	public void testLogin() throws InterruptedException {
	    // 1. Find the username box and type "standard_user"
	    driver.findElement(By.id("user-name")).sendKeys("standard_user");

	    // 2. Find the password box and type "secret_sauce"
	    driver.findElement(By.id("password")).sendKeys("secret_sauce");

	    // 3. Find the login button and click it
	    driver.findElement(By.id("login-button")).click();
	    
	    Thread.sleep(5000);
	}
	
	@AfterMethod
	public void tearDown() {
	    // This closes the browser and ends the session
	    if (driver != null) {
	        driver.quit();
	    }
	}

}
