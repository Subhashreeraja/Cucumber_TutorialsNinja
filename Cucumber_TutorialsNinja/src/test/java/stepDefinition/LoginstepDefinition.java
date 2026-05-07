package stepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginstepDefinition {

    WebDriver driver;
    WebDriverWait wait;

    @Before
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @After
    public void close() {
        if (driver != null) {
            driver.quit();
        }
    }


    @Given("User is on the Home page of TutorialsNinja")
    public void user_is_on_the_home_page_of_tutorials_ninja() {
        driver.get("https://tutorialsninja.com/demo/");
    }

    @Given("User clicks on My Account link")
    public void user_clicks_on_my_account_link() {
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
    }

    @Given("User clicks on Login option")
    public void user_clicks_on_login_option() {
        driver.findElement(By.linkText("Login")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")));
    }

   
    @When("User enters email as {string}")
    public void user_enters_email_as(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")))
            .sendKeys(email);
    }

    @When("User enters password as {string}")
    public void user_enters_password_as(String password) {
        driver.findElement(By.id("input-password")).sendKeys(password);
    }

    @When("User clicks on Login button")
    public void user_clicks_on_login_button() {
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }

   

    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() {

       
        wait.until(ExpectedConditions.urlContains("route=account/account"));

        
        WebElement editAccountLink = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Edit your account information")
            )
        );

        Assert.assertTrue(editAccountLink.isDisplayed(),
            "Login failed! 'Edit your account information' link not found on dashboard.");

        System.out.println("✅ Login Successful: My Account dashboard is displayed.");
        System.out.println("Current URL: " + driver.getCurrentUrl());
    }

    @Then("User should see an error message {string}")
    public void user_should_see_an_error_message(String expectedMessage) {

       
        WebElement errorAlert = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'alert-danger')]")
            )
        );

        String actualMessage = errorAlert.getText();
        System.out.println("Error Message Displayed: " + actualMessage);

        Assert.assertTrue(actualMessage.contains(expectedMessage),
            "Expected error: '" + expectedMessage + "' but got: '" + actualMessage + "'");
    }
}
