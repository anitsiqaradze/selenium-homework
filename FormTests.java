import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class FormTests {
    WebDriver driver;
    JavascriptExecutor js;
    WebDriverWait wait;

    @BeforeClass
    public void setup(){
        driver = new ChromeDriver();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        options.addArguments("--start-maximized");
        options.addArguments("--headless=new");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        js = (JavascriptExecutor) driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));





    }
    @Test
    public void test(){
        // Test data
        String firstName = "Ani";
        String lastName = "Tsikaradze";
        String email = "ani@gmail.com";
        String gender = "Female";
        String mobile = "1234567890";
        String dateOfBirth = "10 November,2025";
        String subject = "Maths";
        String hobby = "Music";
        String address = "Georgia";
        String state = "NCR";
        String city = "Delhi";

        List<String> expectedResults = List.of(
                firstName+ " "+lastName,
                email,
                gender,
                mobile,
                dateOfBirth,
                subject,
                hobby,
                "",
               address,
                state+" "+city
        );

        // open page
        driver.get("https://demoqa.com/automation-practice-form");

        // fill form fields
        driver.findElement(By.id("firstName")).sendKeys(firstName);
        driver.findElement(By.id("lastName")).sendKeys(lastName);
        driver.findElement(By.id("userEmail")).sendKeys(email);

        // select gender
        driver.findElement(By.xpath("//label[@for='gender-radio-2']")).click();

        // enter mobile number
        driver.findElement(By.id("userNumber")).sendKeys(mobile);

        //select date of birth



        WebElement dateInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("dateOfBirthInput")));


        //  js.executeScript("arguments[0].value = '';", dateInput);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", dateInput);

        js.executeScript("arguments[0].click();", dateInput);
        dateInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), dateOfBirth, Keys.ENTER);

        // enter subject
        driver.findElement(By.id("subjectsInput")).sendKeys(subject);
        driver.findElement(By.id("subjectsInput")).sendKeys(Keys.TAB);

        // select hobby
        WebElement hobbiesLabel = driver.findElement(By.cssSelector("label[for='hobbies-checkbox-3']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", hobbiesLabel);
        hobbiesLabel.click();


        driver.findElement(By.id("currentAddress")).sendKeys("Georgia");
        WebElement selectElement = driver.findElement(By.id("react-select-3-input"));
        selectElement.sendKeys("NCR");
        selectElement.sendKeys(Keys.TAB);
        WebElement selectElementCity = driver.findElement(By.id("react-select-4-input"));
        selectElementCity.sendKeys("Delhi");
        selectElementCity.sendKeys(Keys.TAB);

        driver.findElement(By.id("submit")).click();



        wait.until(d -> d.findElement(By.xpath("//div[@class='modal-body']")).isDisplayed());
        List<WebElement> rows = driver.findElements(By.xpath("//div[@class='modal-body']//tr//td[2]"));
        rows.forEach(webElement -> System.out.print(webElement.getText()));



        for(int i = 0; i < 9; i++){
            if(i==7)continue;

            Assert.assertEquals(rows.get(i).getText(), expectedResults.get(i));
        }

















    }

        @AfterClass
     public void tearDOwn(){
      driver.quit();
  }
}
