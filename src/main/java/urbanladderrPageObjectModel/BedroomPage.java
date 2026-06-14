package urbanladderrPageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class BedroomPage {

    WebDriver driver;

    private By bedroomMenu = By.xpath("//span[text()='Bedroom']");

    public BedroomPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickBedroomMenu() {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(bedroomMenu)).perform();
    }

    public void clickSubPage(String name) {
        By sub = By.xpath("//a[contains(text(),'" + name + "')]");
        driver.findElement(sub).click();
    }

    public boolean isBedroomPageDisplayed() {
        return driver.getCurrentUrl().toLowerCase().contains("bedroom");
    }
}