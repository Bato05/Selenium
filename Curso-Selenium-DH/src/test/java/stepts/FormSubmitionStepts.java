package stepts;

import PageObject.PageObjectFakeStore;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FormSubmitionStepts {
    private WebDriver driver;

    private PageObjectFakeStore fakeStorePage;

    /* Etiqueta que sirve para setear los fitsture */
    /* Colocar todolo que necesitamos antes de que se ejecute el test */


    @Given("the user is on the Digital Store Webside")
    public void userIsOnDigitalStoreWebside() {
        Fixtures.setUpClass();
        driver = Fixtures.getDriver();
        driver.get(TestData.URL);
        fakeStorePage = new PageObjectFakeStore(driver);
    }

    @When("the user submits the form with valid date")
    public void userSubmitsFormValidData() {
        fakeStorePage.getNameInput().sendKeys(TestData.NAME);
        fakeStorePage.getAgeInput().sendKeys(TestData.AGE);
        fakeStorePage.getPhoneInput().sendKeys(TestData.PHONE);
        fakeStorePage.getEmailInput().sendKeys(TestData.EMAIL);
        fakeStorePage.getCityInput().sendKeys(TestData.CITY);
        fakeStorePage.getCommentsInput().sendKeys(TestData.COMMENTS);
        fakeStorePage.getSendButton().click();
    }

    @Then("the user should see confirmation massage")
    public void userShouldSeeConfimationMassage() {
        WebElement finalMassage = fakeStorePage.getFinalMassage();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Assert.assertTrue(finalMassage.getText().contains(TestData.CONFIRMATION));
        Assert.assertEquals(TestData.CONFIRMATION, finalMassage.getText());
    }


}
