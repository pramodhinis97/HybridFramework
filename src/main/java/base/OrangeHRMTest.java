package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OrangeHRMTest {
	WebDriver driver;
	@Test
	public void loginModule() throws InterruptedException{
		//driver.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

    // Open URL
		driver.get("https://opensource-demo.orangehrmlive.com/");
		Thread.sleep(2000);

    // Enter Username
		driver.findElement(By.name("username")).sendKeys("Admin");

    // Enter Password
		driver.findElement(By.name("password")).sendKeys("admin123");

    // Click Login
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		Thread.sleep(3000);

    // Confirm login (optional)
		System.out.println("Login successful. Current URL: " + driver.getCurrentUrl());
	}
	
	
	
	
}
