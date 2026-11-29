
package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WomenPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By scholarshipDonation = By.xpath(
        "//a[contains(normalize-space(.), 'Make a Scholarship Donation')]"
    );

    private By joinWomen = By.xpath(
        "//a[contains(normalize-space(.), 'Join Women for A&M')]"
    );

    public WomenPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isScholarshipDonationDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                scholarshipDonation)
        ).isDisplayed();
    }

    public boolean isJoinWomenDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                joinWomen)
        ).isDisplayed();
    }

    public boolean isWomenPageTitleDisplayed() {
        return wait.until(
            ExpectedConditions.titleContains("Women for A&M")
        ) != null;
    }
}
