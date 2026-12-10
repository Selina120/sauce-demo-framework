package com.test.tests;

import com.test.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * 冒烟用例：能打开首页即代表环境链路正常。
 */
public class OpenHomeTest extends BaseTest {

    @Test(groups = "smoke", description = "打开首页应显示 Swag Labs 标题")
    public void openHome() {
        openHomePage();
        Assert.assertEquals(driver.getTitle(), "Swag Labs");
    }
}
