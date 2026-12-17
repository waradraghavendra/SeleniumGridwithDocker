package org.example.base;

import org.example.driver.DriverFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.net.MalformedURLException;
import java.time.Duration;

public class BaseTest {

    private static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) throws MalformedURLException {
        // Allow command-line override via -Dbrowser=firefox, falling back to testng.xml or @Optional
        String targetBrowser = System.getProperty("browser", browser);
        log.info("Initializing {} browser on thread ID: {}", targetBrowser, Thread.currentThread().getId());

        DriverFactory.initDriver(targetBrowser);

        DriverFactory.getDriver().manage().window().maximize();
        DriverFactory.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        DriverFactory.getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            log.error("Test FAILED: {} | Cause: {}", result.getName(), result.getThrowable().getMessage());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            log.info("Test PASSED: {}", result.getName());
        }

        log.info("Quitting browser on thread ID: {}", Thread.currentThread().getId());
        DriverFactory.quitDriver();
    }
}
