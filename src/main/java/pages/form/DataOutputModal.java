package pages.form;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

import java.util.HashMap;
import java.util.Map;

public class DataOutputModal extends BasePage {
    private By title = By.id("example-modal-sizes-title-lg");
    public DataOutputModal(WebDriver driver){
        super(driver);
    }

    private By outputData = By.xpath("//tr/td[2]");

    public boolean isTitleDisplayed(String title){
        return getText(this.title).equals(title);
    }

    public Map<String, String> getData() {
        Map<String, String> data = new HashMap<>();

        driver.findElements(By.xpath("//tbody/tr")).forEach(row -> {
            String key = row.findElement(By.xpath("./td[1]")).getText();
            String value = row.findElement(By.xpath("./td[2]")).getText();

            data.put(key, value);
        });

        return data;
    }

}
