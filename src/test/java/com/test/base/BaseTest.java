package com.test.base;

import com.test.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import org.testng.ITestResult;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
/**
 * 所有用例的父类：负责浏览器启动、关闭和公共等待动作。
 * 用例层只关心业务，不再碰驱动路径和 new ChromeDriver。
 */
public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        // 驱动与浏览器路径都从 config.properties 读，换机器只改配置
        System.setProperty("webdriver.chrome.driver", Config.get("driver.path"));

        ChromeOptions options = new ChromeOptions();
        //使用chrome for testing
        options.setBinary(Config.get("chrome.bin"));

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(Config.getInt("timeout")));

    }

    /*@AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
    */
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                try {
                    Files.createDirectories(Paths.get("target/screenshots"));
                    File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    Files.copy(src.toPath(),
                            Paths.get("target/screenshots/" + result.getName() + "_"
                                    + System.currentTimeMillis() + ".png"));
                } catch (Exception e) {
                    System.out.println("screenshot failed: " + e.getMessage());
                }
            }
            driver.quit();
            driver = null;
        }
    }

    /** 打开首页 */
    protected void openHomePage() {
        driver.get(Config.get("base.url"));
    }

    /** 打开指定页面 */
    protected void open(String url) {
        driver.get(url);
    }

    /** 等元素可点击后点击 */
    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    /** 等元素可见后输入 */
    protected void type(By locator, String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);
    }



    /** 等元素可见后取文本 */
    protected String textOf(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }
}
