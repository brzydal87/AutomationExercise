package tests;

import clients.CustomerClient;
import common.configuration.Config;
import common.listeners.AllureTestExtension;
import common.utils.webdriver.driverfactory.DriverManager;
import common.utils.webdriver.driverfactory.SeleniumExtension;
import models.Customer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.WebDriver;
import steps.AppSteps;
import tests.testcontext.TestContext;

@ExtendWith({AllureTestExtension.class, SeleniumExtension.class})
public abstract class BaseTest {

    protected WebDriver driver;
    protected AppSteps appSteps;
    protected TestContext context;
    protected CustomerClient customerClient;

    @BeforeEach
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get(Config.siteUrl()); //move to config
        //String gridEnabled = System.getProperty("grid", "false");
        appSteps = new AppSteps(driver);
        context = new TestContext();
        customerClient = new CustomerClient();
    }

    @AfterEach
    public void tearDown() {
        for (Object object : context.getCleanupObjects()) {
            if (object instanceof Customer c) {
                customerClient.delete(c);
            }
        }
        if (!Config.reuseDriver()) {
            DriverManager.quitDriver();
        }
    }

    public static class TestWatcher implements AfterTestExecutionCallback {
        @Override
        public void afterTestExecution(ExtensionContext context) throws Exception {
            if (context.getExecutionException().isPresent()) {
                DriverManager.quitDriver(); //TODO forcequitdriver?
            }
        }
    }

    }
        //TODO handle proper allure configuration
        /*    protected void executeConfiguration(Runnable runnable, String description) {
                if (status.executed){
                    AllureUtils.setFixtureName(description);
                } else {
                    status.executed = true;
                    AllureUtils.setFixtureName(description);
                    AllureUtils.takeScreenshotOnFail(runnable, driver);
                    status.passed = true;
                }
                Assumptions.assumeTrue(status.passed, "Set up method failed");
            }

    private static class ConfigurationMethodStatus {
        boolean executed;
        boolean passed;
    }*/

