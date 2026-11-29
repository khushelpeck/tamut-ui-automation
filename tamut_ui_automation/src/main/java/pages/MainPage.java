
package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private final String URL = "https://tamut.edu";

    @FindBy(id = "searchBox")
    private WebElement searchBox;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get(URL);
    }

    public void searchFor(String searchInput) {
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        searchBox.clear();
        searchBox.sendKeys(searchInput + Keys.ENTER);
    }

    public void hoverOverMenu(String menuName) {
        By menuLocator = By.xpath(
            "//*[self::a or self::button]" +
            "[normalize-space()='" + menuName + "']"
        );

        WebElement menu = wait.until(
            ExpectedConditions.visibilityOfElementLocated(menuLocator)
        );

        new org.openqa.selenium.interactions.Actions(driver)
            .moveToElement(menu)
            .perform();
    }

    public void clickLink(String linkText) {
        By linkLocator = By.xpath(
            "//a[normalize-space()='" + linkText + "']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(linkLocator)
        ).click();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

}
