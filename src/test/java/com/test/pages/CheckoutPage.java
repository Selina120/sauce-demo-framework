package com.test.pages;

import com.test.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * 结账页（含信息填写、订单确认、完成提示）：定位符 + 动作，不放断言。
 */
public class CheckoutPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstName    = By.id("first-name");
    private final By lastName     = By.id("last-name");
    private final By postalCode   = By.id("postal-code");
    private final By continueBtn  = By.id("continue");
    private final By finishBtn    = By.id("finish");
    private final By completeHead = By.cssSelector(".complete-header");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Config.getInt("timeout")));
    }

    public void fillInfo(String first, String last, String zip) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(first);
        driver.findElement(lastName).sendKeys(last);
        driver.findElement(postalCode).sendKeys(zip);
    }

    public void continueToOverview() {
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
    }

    public void finishOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(finishBtn)).click();
    }

    public String getCompleteHeader() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completeHead)).getText();
    }
}
