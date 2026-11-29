
package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import java.util.List;

public class AlumniPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By alumniBrick = By.xpath(
        "//a[contains(normalize-space(.), 'Order Alumni Brick')]"
    );

    private By alumniAssociation = By.xpath(
    	    "//a[contains(normalize-space(.), 'Alumni Association Awards')]"
    	);

    private By alumniInformation = By.xpath(
        "//a[contains(normalize-space(.), 'Update Alumni Information')]"
    );

    private By womenForTAMUT = By.xpath(
        "//a[contains(normalize-space(.), 'Women for A&M')]"
    );

    public AlumniPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isAlumniBrickDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(alumniBrick)
        ).isDisplayed();
    }

    public boolean isAlumniAssociationDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(alumniAssociation)
        ).isDisplayed();
    }

    public boolean isAlumniInformationDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(alumniInformation)
        ).isDisplayed();
    }

    public boolean isWomenForTAMUTDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(womenForTAMUT)
        ).isDisplayed();
    }

    public void clickWomenForTAMUT() {
        wait.until(
            ExpectedConditions.elementToBeClickable(womenForTAMUT)
        ).click();
    }
}
