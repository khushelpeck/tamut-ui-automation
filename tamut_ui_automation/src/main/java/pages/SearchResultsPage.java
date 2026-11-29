
package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResultsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isResultDisplayed(String searchText) {
        By result = By.xpath(
            "//a[contains(translate(normalize-space(.),"
            + " 'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
            + " 'abcdefghijklmnopqrstuvwxyz'),"
            + " '" + searchText.toLowerCase() + "')]"
        );

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(result)
        ).isDisplayed();
    }

    public void clickFirstResultContaining(String searchText) {
        By result = By.xpath(
            "(//a[contains(translate(normalize-space(.),"
            + " 'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
            + " 'abcdefghijklmnopqrstuvwxyz'),"
            + " '" + searchText.toLowerCase() + "')])[1]"
        );

        WebElement firstResult = wait.until(
            ExpectedConditions.elementToBeClickable(result)
        );

        firstResult.click();
    }

    public void printMatchingResults(String searchText) {
        By results = By.xpath(
            "//a[contains(translate(normalize-space(.),"
            + " 'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
            + " 'abcdefghijklmnopqrstuvwxyz'),"
            + " '" + searchText.toLowerCase() + "')]"
        );

        List<WebElement> links = driver.findElements(results);

        for (WebElement link : links) {
            System.out.println(
                "Result: " + link.getText()
                + " | URL: " + link.getAttribute("href")
            );
        }
    }
}
