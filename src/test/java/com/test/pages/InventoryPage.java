package com.test.pages;

import com.test.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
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
        for (int i = 0; i < 3; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(addBackpack)).click();
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
                return;
                // 角标出现，加购成功
            } catch (TimeoutException e) {
                // 角标没出现，可能点击丢失，重试一
            }
        }
        throw new IllegalStateException("点击加购后角标未出现");
    }

}
