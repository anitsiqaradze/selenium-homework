package pages.alerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

public class AlertsPage extends BasePage {

    private By alertTextBox = By.cssSelector("a[href='#Textbox']");
    private By demonstrateAlert = By.cssSelector("button[onclick='promptbox()'");
    private By alertOutput = By.id("demo1");

    public AlertsPage(WebDriver driver){
        super(driver);
    }



    public AlertsPage openAlert(){
        click(alertTextBox);
        click(demonstrateAlert);
        return this;
    }

    public AlertsPage acceptAlertWithText(String text){
        Alert alert = switchToAlert();
        alert.sendKeys(Keys.CONTROL+"a");
        alert.sendKeys(text);
        alert.accept();
        return this;
    }

    public String getAlertTextOutput(){
        return getText(alertOutput);
    }


}
