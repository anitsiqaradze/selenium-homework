import base.TestBase;
import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.alerts.AlertsPage;
import utils.DriverFactory;

import static org.testng.Assert.assertEquals;


public class AlertTests extends TestBase {
    AlertsPage  alertsPage;

    @BeforeMethod
    public void beforeEach(){
        getDriver().get("https://demo.automationtesting.in/Alerts.html");
        alertsPage = new AlertsPage(getDriver());
    }

    @Test
    @Description("This test attempts to accept alert with text and verify whether passed text is shown on main page.")

    public void alertTest(){

       String alertOutput = alertsPage.openAlert()
                .acceptAlertWithText("Ani")
               .getAlertTextOutput();
       String expectedAlertOutput = "Hello Ani How are you today";

       assertEquals(alertOutput,expectedAlertOutput);



    }

}
