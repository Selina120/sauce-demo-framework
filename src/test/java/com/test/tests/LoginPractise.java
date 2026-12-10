package com.test.tests;

import com.test.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class LoginPractise {

        private WebDriver driver;
        private WebDriverWait wait;

        @BeforeMethod
        public void setUp() {
            System.setProperty("webdriver.chrome.driver", Config.get("driver.path"));
            ChromeOptions options = new ChromeOptions();
            options.setBinary(Config.get("chrome.bin"));
            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }

        @AfterMethod
        public void tearDown() {
            if (driver != null) { driver.quit(); driver = null; }
        }

        //打开网页

        //登录成功


            // 定位  + 操作 +断言

     //@Test()
    //断言登录成功网页title


    }


