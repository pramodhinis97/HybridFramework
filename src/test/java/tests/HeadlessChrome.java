package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class HeadlessChrome {
	WebDriver driver;
	@Test
	public void headlessTest() {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new");      // modern headless mode
		options.addArguments("--window-size=1920,1080");

		driver = new ChromeDriver(options);
		
		driver.get("https://www.google.com");
		System.out.println("TEST CASE PASSED SUCCESSFULLY");
	}

}
