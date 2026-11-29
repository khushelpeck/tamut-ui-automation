
package pages;

import java.time.Duration;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ComputerSciencePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By accreditation = By.xpath(
    	    "//a[normalize-space()='Accreditation' and contains(@href, '/computer-science/accreditation.html')]"
    	);

    private By faculty = By.xpath(
        "//a[contains(normalize-space(.), 'Faculty')]"
    );

    private By applyHere = By.xpath(
    	    "//a[contains(normalize-space(.), 'Apply to A&M Texarkana Today')]"
    	);

    private By visitUs = By.xpath(
    	    "//a[normalize-space()='Visit Us' and contains(@href, '/visit/index.html')]"
    	);

    public ComputerSciencePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isAccreditationDisplayed() {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(@href, 'accreditation.html')]")
            )
        );

        ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                element
            );

        return element.isDisplayed();
    }
   

    public boolean isFacultyDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(faculty)
        ).isDisplayed();
    }

    public boolean isApplyHereDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(applyHere)
        ).isDisplayed();
    }

    public boolean isVisitUsDisplayed() {
        return wait.until(driver ->
            driver.findElements(visitUs).stream()
                .anyMatch(WebElement::isDisplayed)
        );
    }
    
    public void clickVisitUs() {
        WebElement element = wait.until(driver ->
            driver.findElements(visitUs).stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElse(null)
        );

        ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                element
            );

        wait.until(
            ExpectedConditions.elementToBeClickable(element)
        ).click();
    }

}
