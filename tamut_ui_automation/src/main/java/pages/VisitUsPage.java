
package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class VisitUsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By upcomingEvents = By.xpath(
        "//a[contains(normalize-space(.), 'Upcoming Events')]"
    );

    private By campusTour = By.xpath(
        "//a[contains(normalize-space(.), 'Schedule a Campus Tour')]"
    );

    private By virtualTour = By.xpath(
        "//a[contains(normalize-space(.), 'Virtual Tour')]"
    );

    public VisitUsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isUpcomingEventsDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(upcomingEvents)
        ).isDisplayed();
    }

    public boolean isCampusTourDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(campusTour)
        ).isDisplayed();
    }

    public boolean isVirtualTourDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(virtualTour)
        ).isDisplayed();
    }

    public boolean isVisitUsTitleDisplayed() {
        return driver.getTitle().contains("Visit Us");
    }

}
