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

public class AddToCartTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(ConfigReader.getUrl());
    }

    @Test
    public void testAddSauceLabsBackpackToCart() {
        // Login
        driver.findElement(By.id("user-name")).sendKeys(ConfigReader.getUsername());
        driver.findElement(By.id("password")).sendKeys(ConfigReader.getPassword());
        driver.findElement(By.id("login-button")).click();
        
        // Add Sauce Labs Backpack to cart
        String addToCartXpath = "//div[text()='Sauce Labs Backpack']/ancestor::div[@class='inventory_item']//button";
        driver.findElement(By.xpath(addToCartXpath)).click();
        
        // Verify cart count increased to 1
        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(cartCount, "1", "Cart should show 1 item");
        
        // Go to cart and verify product is there
        driver.findElement(By.className("shopping_cart_link")).click();
        String cartProductName = driver.findElement(By.xpath("//div[@class='inventory_item_name']")).getText();
        Assert.assertEquals(cartProductName, "Sauce Labs Backpack");
        
        System.out.println("✅ Test Passed: Sauce Labs Backpack successfully added to cart");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}