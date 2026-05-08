package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.ConfigReader;

public class LoginTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        // Auto setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(ConfigReader.getUrl());  // URL from config.properties
    }

    @Test
    public void testLoginWithStandardUser() {
        // Perform login
        driver.findElement(By.id("user-name")).sendKeys(ConfigReader.getUsername());
        driver.findElement(By.id("password")).sendKeys(ConfigReader.getPassword());
        driver.findElement(By.id("login-button")).click();

        // Check if login successful by verifying inventory page element
        boolean isInventoryDisplayed = driver.findElement(By.className("inventory_list")).isDisplayed();
        Assert.assertTrue(isInventoryDisplayed, "Login failed for standard_user!");
        
        System.out.println("✅ Login successful for: " + ConfigReader.getUsername());
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();  // Close browser after test
        }
    }
}