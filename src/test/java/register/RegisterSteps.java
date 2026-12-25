package register;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Path;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("I am on the registration page")
    public void iAmOnTheRegistrationPage() {
        driver.get(Path.of("site", "Register.html").toUri().toString());
    }

    @When("I fill in the form with valid details")
    public void iFillInTheFormWithValidDetails() {
        type("dp", "01/01/1990");
        type("member_firstname", "Anna");
        type("member_lastname", "Svensson");
        type("member_emailaddress", "anna@example.com");
        type("member_confirmemailaddress", "anna@example.com");
        type("signupunlicenced_password", "Password123");
        type("signupunlicenced_confirmpassword", "Password123");
        tick("sign_up_26");
        tick("fanmembersignup_agreetocodeofethicsandconduct");
    }

    @When("I leave the last name empty")
    public void iLeaveTheLastNameEmpty() {
        driver.findElement(By.id("member_lastname")).clear();
    }

    @When("I retype the password as {string}")
    public void iRetypeThePasswordAs(String password) {
        type("signupunlicenced_confirmpassword", password);
    }

    @When("I accept the terms and conditions")
    public void iAcceptTheTermsAndConditions() {
        tick("sign_up_25");
    }

    @When("I submit the form")
    public void iSubmitTheForm() {
        driver.findElement(By.name("join")).click();
    }

    @Then("my account is created")
    public void myAccountIsCreated() {
        wait.until(ExpectedConditions.urlContains("Success.html"));
        String heading = driver.findElement(By.cssSelector("h2.text-center")).getText();
        assertEquals("THANK YOU FOR CREATING AN ACCOUNT WITH BASKETBALL ENGLAND", heading);
    }

    @Then("I see the error {string} for the field {string}")
    public void iSeeTheErrorForTheField(String expected, String field) {
        By message = By.cssSelector("span[data-valmsg-for='" + field + "']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(message));
        assertEquals(expected, driver.findElement(message).getText());
        assertTrue(driver.getCurrentUrl().endsWith("Register.html"));
    }

    private void type(String id, String text) {
        driver.findElement(By.id(id)).clear();
        driver.findElement(By.id(id)).sendKeys(text);
    }

    private void tick(String id) {
        WebElement checkbox = driver.findElement(By.id(id));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
    }
}