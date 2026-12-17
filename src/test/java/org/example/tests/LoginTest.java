package org.example.tests;

import org.example.base.BaseTest;
import org.example.driver.DriverFactory;
import org.example.pages.LoginPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(LoginTest.class);

    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        log.info("Starting testValidLogin on thread: {}", Thread.currentThread().getId());

        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.navigateTo("https://www.scriptedqa.com/");
        loginPage.login(requiredCredential("login.username", "LOGIN_USERNAME"),
                requiredCredential("login.password", "LOGIN_PASSWORD"));

        String actualTitle = DriverFactory.getDriver().getTitle();
        log.info("Page title after login: {}", actualTitle);

        Assert.assertEquals(actualTitle, "Scripted QA", "User should be redirected to the Dashboard.");
    }

    @Test(priority = 2, description = "Verify error message on invalid credentials")
    public void testInvalidLogin() {
        log.info("Starting testInvalidLogin on thread: {}", Thread.currentThread().getId());

        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.navigateTo("https://www.scriptedqa.com/");
        loginPage.login("invalidUser", "wrongPassword");

        String errorMessage = loginPage.getErrorMessage();
        log.warn("Received login error message: {}", errorMessage);

        Assert.assertTrue(errorMessage.contains("Oops! The credentials are incorrect."),
                "Expected invalid credentials error message was not displayed.");
    }

    private String requiredCredential(String propertyName, String environmentVariable) {
        String credential = System.getProperty(propertyName, System.getenv(environmentVariable));
        if (credential == null || credential.isBlank()) {
            throw new IllegalStateException("Set " + environmentVariable + " or -D" + propertyName
                    + " to run the valid-login test.");
        }
        return credential;
    }
}
