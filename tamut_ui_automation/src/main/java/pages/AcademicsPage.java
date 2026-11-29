
package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AcademicsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By undergraduatePrograms =
        By.xpath("//a[contains(normalize-space(.), 'Undergraduate Programs')]");

    private By graduatePrograms =
        By.xpath("//a[contains(normalize-space(.), 'Graduate Programs')]");

    private By doctorateProgram =
        By.xpath("//a[contains(normalize-space(.), 'Doctorate Program')]");

    private By onlinePrograms =
        By.xpath("//a[contains(normalize-space(.), 'Online Programs')]");

    private By computerScienceHeading =
    	    By.xpath("//*[contains(normalize-space(.), 'Computer Science')]");
    
    public AcademicsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isUndergraduateProgramsDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                undergraduatePrograms)).isDisplayed();
    }

    public boolean isGraduateProgramsDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                graduatePrograms)).isDisplayed();
    }

    public boolean isDoctorateProgramDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                doctorateProgram)).isDisplayed();
    }

    public boolean isOnlineProgramsDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                onlinePrograms)).isDisplayed();
    }

    public void clickComputerScienceLearnMore() {

        By computerScienceLink = By.cssSelector(
            "a[href='computer-science/index.html']"
        );

        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(computerScienceLink)
        );

        ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                element
            );

        element.click();

        wait.until(
            ExpectedConditions.urlContains(
                "/academic-programs/computer-science/index.html"
            )
        );

        System.out.println("Navigated to: " + driver.getCurrentUrl());
    }
    }