package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.List;

public class DashBoardTest {

    public WebDriver driver;

    @Test
    public void loginAndCheckSize() throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(2000);

        // LOGIN
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(2000);

        // FIND MENU ITEMS
        List<WebElement> menuItems = driver.findElements(
                By.cssSelector(".oxd-text.oxd-text--span.oxd-main-menu-item--name")
                
        );
        		Thread.sleep(3000);

        // ASSERT MENU COUNT = 12
        Assert.assertEquals(menuItems.size(), 12, "Menu item does NOT match!");
        Thread.sleep(3000);
        System.out.println(menuItems.size());

        driver.quit();
    }
   
}

