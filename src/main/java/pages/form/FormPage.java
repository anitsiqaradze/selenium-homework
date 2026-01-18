package pages.form;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

public class FormPage extends BasePage {

    private By firstName  = By.id("firstName");
    private By lastName =  By.id("lastName");
    private By email =   By.id("userEmail");
    private By femaleGender = By.cssSelector("label[for='gender-radio-2']");
    private By mobile = By.id("userNumber");
    private By musicHobby = By.cssSelector("label[for='hobbies-checkbox-3']");
    private By dobInput = By.id("dateOfBirthInput");
    private By subjectsInput = By.id("subjectsInput");
    private By addressInput = By.id("currentAddress");

    //react select inputs
    private By stateInput = By.id("react-select-3-input");
    private By citySelectField = By.id("react-select-4-input");

    private By submit = By.id("submit");



    public FormPage(WebDriver driver){
        super(driver);

    }

    public FormPage setFirstName(String value){
        type(firstName, value);
        return this;
    }

    public FormPage setLastName(String value){
        type(lastName, value);
        return this;
    }
    public FormPage setEmail(String value){
        type(email, value);
        return this;
    }
    public FormPage selectFemaleGender(){
        click(femaleGender);
        return this;
    }
    public FormPage setMobile(String number){
        type(mobile, number);
        return this;
    }

    public FormPage selectMusicHobby(){
        click(musicHobby);
        return this;
    }

    public FormPage setDateOfBirth(String dateOfBirth){
        selectAndType(dobInput, dateOfBirth);
        return this;
    }

    public FormPage setSubjects(String subject){
         typeAndEnter(subjectsInput, subject);
         return this;
    }

    public FormPage setAddress(String address){
        type(addressInput, address);
        return this;
    }

    public FormPage selectState(String state){
        typeAndEnter(stateInput, state);
        return this;
    }

    public FormPage selectCity(String city){
        typeAndEnter(citySelectField, city);
        return this;
    }

    public DataOutputModal submit(){
        click(submit);
        return new DataOutputModal(driver);
    }

    public void scrollToSubmit(){
        scroll(submit);
    }




}
