package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import utils.DriverFactory;

public class TestBase {

    @BeforeMethod
    public void setUp(){
        DriverFactory.initDriver();
    }

    @AfterMethod
    public void tearDown(){
        DriverFactory.quitDriver();
    }

    protected WebDriver getDriver(){
        return DriverFactory.getDriver();
    }
}
