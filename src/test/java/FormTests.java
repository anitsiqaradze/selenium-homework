import base.TestBase;
import io.qameta.allure.Description;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.form.DataOutputModal;
import pages.form.FormPage;
import utils.DriverFactory;

import java.util.Map;

import static org.testng.Assert.assertEquals;
import static org.testng.AssertJUnit.assertTrue;

public class FormTests extends TestBase {
    private FormPage formPage;

    @BeforeMethod
    public void beforeEach(){
        getDriver().get("https://demoqa.com/automation-practice-form");
        formPage = new FormPage(getDriver());
    }

    @Test
    @Description("This test attempts to fill form data and verify with resulted data on modal")

    public void fillFormTest(){
        formPage.scrollToSubmit();
        DataOutputModal dataOutputModal = formPage.setFirstName("Ani")
                .setLastName("Tsikaradze")
                .setEmail("ani@gmail.com")
                .selectFemaleGender()
                .setMobile("1234567890")
                .setDateOfBirth("25 Dec 2025")
                .setSubjects("Maths")
                .selectMusicHobby()
                .setAddress("Georgia")
                .selectState("NCR")
                .selectCity("Noida")
                .submit();


        assertTrue(dataOutputModal.isTitleDisplayed("Thanks for submitting the form"));

        Map<String, String> data =  dataOutputModal.getData();
        assertEquals(data.get("Student Name"),"Ani Tsikaradze");
        assertEquals(data.get("Student Email"),"ani@gmail.com");
        assertEquals(data.get("Gender"),"Female");
        assertEquals(data.get("Mobile"),"1234567890");
        assertEquals(data.get("Date of Birth"),"25 December,2025");
        assertEquals(data.get("Subjects"),"Maths");
        assertEquals(data.get("Hobbies"),"Music");
        assertEquals(data.get("Address"),"Georgia");
        assertEquals(data.get("State and City"),"NCR Noida");

    }
}
