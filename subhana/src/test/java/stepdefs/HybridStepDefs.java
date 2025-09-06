package stepdefs;

import static org.testng.Assert.assertTrue;

import config.BrowserFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HybridStepDefs {
    private WebDriver driver;

    @Given("I open the login page")
    public void openLoginPage() {
        driver = BrowserFactory.createDriver(
                System.getenv("BROWSER") != null ? System.getenv("BROWSER") : "chrome");
        driver.get("https://example.com/login");
    }

    @When("I login with username \"{string}\" and password \"{string}\"")
    public void login(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("loginBtn")).click();
    }

    @Then("I should see the dashboard")
    public void verifyDashboard() {
        assertTrue(driver.getTitle().contains("Dashboard"));
        driver.quit();
    }

    @Then("the API should return status 200 for user \"{string}\"")
    public void verifyApi(String username) {
        Response response = RestAssured.get("https://api.example.com/user/" + username);
        assertTrue(response.getStatusCode() == 200);
    }

}
