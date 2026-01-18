package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;

    public BasePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        actions = new Actions(driver);
    }

    protected void click(By locator){
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        }
        catch(Exception e){
            jsClick(element);
        }
    }


    protected void jsClick(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", element);
    }
    protected void type(By locator, String value){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.sendKeys(value);
    }

    protected void selectAndType(By locator, String value){
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        element.click();
        element.sendKeys(Keys.CONTROL+"a");
        element.sendKeys(value);
         element.sendKeys(Keys.ENTER);
    }



    protected void typeAndEnter(By locator, String value){
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.sendKeys(value);
        element.sendKeys(Keys.ENTER);
    }

    protected String getText(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    protected void scroll(By locator){
        actions.scrollToElement(driver.findElement(locator)).perform();
    }

    protected Alert switchToAlert(){
        wait.until(ExpectedConditions.alertIsPresent());
        return driver.switchTo().alert();
    }

//    protected void click(By locator){
//        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
//    }
//
//    protected void type(By locator, String value) {
//        WebElement element =
//                wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
//
//
//        element.sendKeys(value);
//    }
//
//
//    protected String getText(By locator){
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
//    }

//    protected void clickJSExecutor(By locator) {
//        WebElement element =
//                wait.until(ExpectedConditions.presenceOfElementLocated(locator));
//
//        try {
//            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
//        } catch (Exception e) {
//            ((JavascriptExecutor) driver)
//                    .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
//            ((JavascriptExecutor) driver)
//                    .executeScript("arguments[0].click();", element);
//        }
//    }
//
//    protected void selectInput(By locator, String value){
//        actions.moveToElement(wait.until(ExpectedConditions.visibilityOfElementLocated(locator))).click().sendKeys(value).sendKeys(Keys.ENTER).perform();
//    }




}
