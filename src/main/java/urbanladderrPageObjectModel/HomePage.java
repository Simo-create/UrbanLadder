package urbanladderrPageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    private By closePopup = By.xpath("//a[@class='close-reveal-modal hide-mobile']");
    private By livingMenu = By.xpath("//span[text()='Living']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(1));
    }

    public void openHomePage() {
        driver.get("https://www.urbanladder.com/");
        closePopupIfPresent();
    }

    public void closePopupIfPresent() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(closePopup)).click();
        } catch (Exception ignored) {
            // popup which doesn't appear
        }
    }

    public void clickLivingMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(livingMenu)).click();
    }
}