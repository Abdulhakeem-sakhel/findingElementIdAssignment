package QATesting_selenium.test.findid;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FindLoginElement {
	
	public static final String BASE_URL = "https://www.coursera.org/";
	public static final String LOGIN_PATH = "login";
	public static String emailElementID = "cds-react-aria-:R1conakkq:";
	private WebDriver webDriver;
	
	
	@BeforeClass
	public void setUp() {
		WebDriverManager.chromedriver().setup();
		
		webDriver = new ChromeDriver();
		webDriver.get(BASE_URL + LOGIN_PATH);
	}
	
	@Test
	public void findEmail() {
		WebElement emailElement = webDriver.findElement(By.id(emailElementID));
		assertTrue(emailElement.isDisplayed());
		assertTrue(emailElement.isEnabled());
	}
	
	@AfterClass
	public void close() {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		webDriver.quit();
	}
}
