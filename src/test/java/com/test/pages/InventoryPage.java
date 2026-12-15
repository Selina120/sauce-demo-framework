package com.test.pages;

import com.test.config.Config;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * 商品列表页：定位符 + 动作，不放断言。
 */
public class InventoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageTitle   = By.cssSelector(".title");
    private final By addBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartBadge   = By.cssSelector(".shopping_cart_badge");
    private final By cartLink    = By.cssSelector(".shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Config.getInt("timeout")));
    }

    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public String getCartBadge() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
    }

    public void goToCart() {
        for (int i = 0; i < 3; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
            try {
                wait.until(ExpectedConditions.urlContains("cart.html"));
                return;
            } catch (TimeoutException e) {
                // 没跳转，重试一次
            }
        }
        throw new IllegalStateException("点击购物车后未跳转到 cart 页面");
    }
    public void addBackpackToCart() {
        boolean headless = Boolean.parseBoolean(
                System.getProperty("headless", Config.getOrDefault("headless", "false")));

        for (int i = 0; i < 3; i++) {
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addBackpack));

            if (headless) {
                // CI 无头环境：坐标投递不可靠，直接触发 DOM 事件保证业务逻辑被覆盖
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
            } else {
                // 真浏览器：保留原生点击，覆盖“用户能不能真的点到”
                btn.click();
            }

            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
                return;
            } catch (TimeoutException e) {
                // 角标没出现，重试一次
            }
        }
        throw new IllegalStateException("点击加购后角标未出现");
    }

    /** 诊断：按钮中点上的实际元素是不是它自己（被遮挡就返回 false） */
    public boolean isBackpackHitByPointer() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(addBackpack));
        Object hit = ((JavascriptExecutor) driver).executeScript(
                "var r = arguments[0].getBoundingClientRect();" +
                        "var e = document.elementFromPoint(r.left + r.width / 2, r.top + r.height / 2);" +
                        "return e === arguments[0] || arguments[0].contains(e);", btn);
        return Boolean.TRUE.equals(hit);
    }


}
