package ui.stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import ui.pages.LoginPage;
import ui.utils.DriverFactory;
import ui.utils.ExcelUtil;

public class LoginSteps {

    WebDriver driver;
    LoginPage page;

    @Given("user is on login page")
    public void openSite() {
        driver = DriverFactory.driver;          // get initialized driver
        page = new LoginPage(driver);           // initialize AFTER driver

        driver.get("https://the-internet.herokuapp.com/login");
    }

    @When("user enters username and password from excel")
    public void enterData() {

        String user = ExcelUtil.getData(1, 0);
        String pass = ExcelUtil.getData(1, 1);

        page.enterUsername(user);
        page.enterPassword(pass);
    }

    @Then("user clicks login")
    public void clickLogin() {
        page.clickLogin();
    }
}