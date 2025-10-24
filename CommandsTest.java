import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommandsTest {

    public static void main(String[] args) {
        // 1. open chrome browser
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // 2. navigate to dynamic controls page
            driver.get("https://the-internet.herokuapp.com/dynamic_controls");

            // 3. click enable button
            WebElement enableButton = driver.findElement(By.xpath("//button[text()='Enable']"));
            enableButton.click();

            // 4. check that input field is enabled
            WebElement inputField = driver.findElement(By.xpath("//input[@type='text']"));
            wait.until(ExpectedConditions.elementToBeClickable(inputField));

            // checking if message has appeared
            WebElement messageElement = driver.findElement(By.id("message"));
            wait.until(ExpectedConditions.visibilityOf(messageElement));

            boolean isInputEnabled = inputField.isEnabled();
            String text = messageElement.getText();
            System.out.println("Message text: '" + text + "', Input enabled: " + isInputEnabled);

            if(isInputEnabled && text.contains("enabled")) {
                System.out.println("Input field enabled and message visible");
            }

            // 5 check that button text has changed from "Enable" to "Disable"
            String buttonText = driver.findElement(By.xpath("//button[text()='Disable']")).getText();
            if(buttonText.equals("Disable")) {
                System.out.println("Button text changed successfully");
            }

            // 6 enter bootcamp in input field
            inputField.sendKeys("Bootcamp");
            inputField.clear();


            // 7 Navigate to drag and drop page
            driver.navigate().to("https://the-internet.herokuapp.com/drag_and_drop");

            // 8 check that columns A and B have same Y coordinate
            WebElement columnA = driver.findElement(By.id("column-a"));
            WebElement columnB = driver.findElement(By.id("column-b"));

            if(columnA.getRect().getY() == columnB.getRect().getY()){
                System.out.println("Column A and B aligned horizontally");
            }

        } catch (Exception e) {
            System.err.println("Test failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}