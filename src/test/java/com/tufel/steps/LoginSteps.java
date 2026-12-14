package com.tufel.steps;

import com.tufel.pages.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {
    private WebDriver driver;
    private LoginPage loginPage;

    @Given("the user opens the demo store login page")
    public void openLoginPage() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    @When("the user signs in with username {string} and password {string}")
    public void signIn(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("the inventory page should be displayed")
    public void inventoryShouldDisplay() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(d -> d.getCurrentUrl().contains("inventory"));
        assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
