package com.test.tests;

import com.test.base.BaseTest;
import com.test.pages.LoginPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * 数据驱动示例：一份代码，多组数据。
 * 三行数据 → 同一个方法执行三次，报告里会出现三条执行记录，每条带自己的参数。
 */
public class LoginDataTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                // 账号, 密码, 是否应该登录成功
                {"standard_user", "secret_sauce", true},
                {"standard_user", "wrong_pass", false},
                {"locked_out_user", "secret_sauce", false}
        };
    }

    @Test(dataProvider = "loginData", groups = "regression",
            description = "同一登录流程跑多组数据：正确账号进列表页，错误或锁定账号应提示错误")
    public void loginWithData(String user, String pwd, boolean shouldSucceed) {
        openHomePage();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(user, pwd);

        if (shouldSucceed) {
            // 等跳转落地再断言，避免点击后立刻取 URL 的竞态
            wait.until(ExpectedConditions.urlContains("inventory"));
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
                    "正确账号登录后未进入商品列表页");
        } else {
            Assert.assertTrue(loginPage.getErrorMessage().length() > 0,
                    "登录失败时应提示错误信息");
        }
    }
}
