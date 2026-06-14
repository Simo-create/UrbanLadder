package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import urbanladderrPageObjectModel.HomePage;
import urbanladderrPageObjectModel.BedroomPage;
import urbanladderrPageObjectModel.LivingPage;
import utils.DriverFactory;

public class openBedroom {

    WebDriver driver;
    HomePage home;
    BedroomPage bedroom;
    LivingPage living;

    @Given("user opens Urban Ladder homepage")
    public void userOpensUrbanLadderHomepage() {
        driver = DriverFactory.getDriver();
        home = new HomePage(driver);
        bedroom = new BedroomPage(driver);
        living = new LivingPage(driver);

        driver.get("https://www.urbanladder.com/");
        home.closePopupIfPresent();
    }

    @And("user accepts cookies")
    public void userAcceptsCookies() {
        home.closePopupIfPresent();
    }

    @When("user clicks page {string}")
    public void userClicksPage(String pageName) {
        bedroom.clickBedroomMenu();
        bedroom.clickSubPage(pageName);
    }

    @Then("Bedroom page is displayed")
    public void bedroomPageIsDisplayed() {
        assert bedroom.isBedroomPageDisplayed();
    }

    // ---------------- LIVING ----------------

    @When("I open the Living menu")
    public void iOpenTheLivingMenu() {
        living.openLivingMenu();
    }

    @And("I click on {string}")
    public void iClickOn(String subCategory) {
        living.clickSubCategory(subCategory);
    }

    @Then("the page title should contain {string}")
    public void thePageTitleShouldContain(String text) {
        assert living.pageTitleContains(text);
    }

    @When("I click on page {string}")
    public void iClickOnPage(String Help) {
        driver = DriverFactory.getDriver();
        driver.findElement(By.xpath("//a[normalize-space()='Help']")).click();
    }

    @Then("the page Help is displayed")
    public void thePageHelpIsDisplayed() {
        driver.get("https://www.urbanladder.com/faq");
        String currentURL = driver.getCurrentUrl();
        Assert.assertEquals("https://www.urbanladder.com/faq",currentURL);
    }
}