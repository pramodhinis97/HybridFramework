package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.OrangeHRMTest;
	
public class AdminPage extends OrangeHRMTest {
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	public void addMember() throws InterruptedException  {
		
		WebElement adminMenu = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Admin']")));
        adminMenu.click();

        System.out.println("Admin module clicked successfully!");
        
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[oxd-icon oxd-main-menu-item--icon]"))).click();

    // Click Add button
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[oxd-button oxd-button--medium oxd-button--secondary='Add']"))).click();

    // Select User Role (ESS)
		WebElement userRoleDropdown = wait.until(
            ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='oxd-select-text oxd-select-text--active'])[1]"))
    );
		userRoleDropdown.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='ESS']"))).click();

    // Enter Employee Name
		WebElement empNameInput = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Type for hints...']"))
    );
    empNameInput.sendKeys("Odis Adalwin");
    Thread.sleep(2000); // allow dropdown to load

    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Odis')]"))).click();

    // Select Status (Enabled)
    WebElement statusDropdown = driver.findElement(By.xpath("(//div[@class='oxd-select-text--after'])[2]"));
    statusDropdown.click();
    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Enabled']"))).click();

    // Enter Username
    driver.findElement(By.xpath("(//input[@autocomplete='off'])[1]")).sendKeys("TestUser123");

    // Enter Password
    driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("Test@1234");

    // Confirm Password
    driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Test@1234");

    // Click Save
    driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();

    // Verification: check success toast message
    wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//p[contains(text(),'Successfully Saved')]")
    ));

    System.out.println("User added successfully!");

    driver.quit();
}
}

