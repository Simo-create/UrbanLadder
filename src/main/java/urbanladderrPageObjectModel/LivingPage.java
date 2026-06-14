package urbanladderrPageObjectModel;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LivingPage {

    WebDriver driver;

    private By livingMenu = By.xpath("//span[text()='Living']");

    public LivingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openLivingMenu() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(livingMenu));

        Actions actions = new Actions(driver);
        actions.moveToElement(menu).perform();

        try { Thread.sleep(400); } catch (InterruptedException ignored) {}
    }

    public void clickSubCategory(String name) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1));

        By locator = By.xpath("//a[.//p[normalize-space()='" + name + "']]");

        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

        try { Thread.sleep(300); } catch (InterruptedException ignored) {}

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public boolean pageTitleContains(String text) {
        return driver.getTitle().toLowerCase().contains(text.toLowerCase());
    }
}