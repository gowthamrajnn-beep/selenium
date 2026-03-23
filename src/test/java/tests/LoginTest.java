package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.JsonUtils;
import utils.ScreenshotUtils;

import java.util.Map;

public class LoginTest extends BaseTest {

    @Test
    @Description("Verify login using JSON test data")
    public void loginTest() throws Exception {

        Map<String, String> data = JsonUtils.getLoginData();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(data.get("username"), data.get("password"));

        try {
            Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
        } catch (AssertionError e) {
            ScreenshotUtils.captureScreenshot(driver);
            throw e;
        }
    }
}
