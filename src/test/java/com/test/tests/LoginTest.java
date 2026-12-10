package com.test.tests;

import com.test.base.BaseTest;
import com.test.config.Config;
import com.test.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * 登录用例：只调页面方法 + 写断言，一个 By 都没有。
 */
public class LoginTest extends BaseTest {

    @Test(groups = "smoke", description = "正确账号密码登录后跳转到商品列表页")
    public void loginSuccess() {
        openHomePage();
        new LoginPage(driver).login(Config.get("user"), Config.get("user.pwd"));
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
                "登录后未跳转到商品列表页");
    }

    @Test(groups = "regression", description = "输入错误密码时应提示用户名或密码不匹配")
    public void loginWithWrongPassword() {
        openHomePage();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(Config.get("user"), "wrong_pwd");
         /*
        Assert.assertTrue(loginPage.getErrorMessage().contains("XXXX"),
                "密码错误时未提示预期文案");*/
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"),
                "密码错误时未提示预期文案");
    }
}
