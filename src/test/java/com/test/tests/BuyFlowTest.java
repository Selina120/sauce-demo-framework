package com.test.tests;

import com.test.base.BaseTest;
import com.test.config.Config;
import com.test.pages.CartPage;
import com.test.pages.CheckoutPage;
import com.test.pages.InventoryPage;
import com.test.pages.LoginPage;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

/**
 * 端到端下单流程：登录 → 加购 → 购物车 → 填写信息 → 提交订单。
 * 用例层只有业务语义和断言，没有一个 By。
 */
public class BuyFlowTest extends BaseTest {

    @Test(groups = "smoke",description = "登录后加购并提交订单，应显示订单完成页")
    public void buyFlow() {
        // 软断言：一处失败不中断，全部跑完在最后统一报
        SoftAssert sa = new SoftAssert();

        // 1. 登录
        openHomePage();
        new LoginPage(driver).login(Config.get("user"), Config.get("user.pwd"));
        Reporter.log("1. 登录", true);

        // 2. 加购 + 角标断言（把失败点前移）
        InventoryPage inventory = new InventoryPage(driver);
        sa.assertEquals(inventory.getTitle(), "Products", "登录后未进入商品列表页");
        Reporter.log("headless=" + System.getProperty("headless", "false")
                + "，加购按钮是否被遮挡: " + inventory.isBackpackHitByPointer(), true);
        inventory.addBackpackToCart();
        sa.assertEquals(inventory.getCartBadge(), "1", "加购失败，购物车数量不是 1");
        Reporter.log("2. 加购并校验角标", true);
        // 3. 进购物车 → 结账
        inventory.goToCart();
        new CartPage(driver).goToCheckout();

        // 4. 填写收货信息 → 继续
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.fillInfo("test", "demo", "123456");
        checkout.continueToOverview();

        // 5. 提交订单
        checkout.finishOrder();

        // 6. 最终断言 + 统一提交
        sa.assertEquals(checkout.getCompleteHeader(), "Thank you for your order!",
                "订单未提交成功");
        sa.assertAll();   // 少了这行，上面所有软断言都不会报失败
    }
}
