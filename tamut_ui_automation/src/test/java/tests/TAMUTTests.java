
package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.MainPage;
import pages.VisitUsPage;
import pages.ComputerSciencePage;
import pages.AcademicsPage;
import pages.WomenPage;
import pages.AlumniPage;
import pages.SearchResultsPage;

public class TAMUTTests {

    private WebDriver driver;

    private MainPage mainPage;
    private VisitUsPage visitUsPage;
    private ComputerSciencePage computerSciencePage;
    private AcademicsPage academicsPage;
    private WomenPage womenPage;
    private AlumniPage alumniPage;
    private SearchResultsPage searchResultsPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        mainPage = new MainPage(driver);
        visitUsPage = new VisitUsPage(driver);
        computerSciencePage = new ComputerSciencePage(driver);
        academicsPage = new AcademicsPage(driver);
        womenPage = new WomenPage(driver);
        alumniPage = new AlumniPage(driver);
        searchResultsPage = new SearchResultsPage(driver);

        mainPage.open();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Test Case 1: Verify Visit Us page from the TAMUT main site
    @Test
    public void TC1_VerifyVisitUsPage() {

        mainPage.hoverOverMenu("About");
        mainPage.clickLink("Visit Us");

        Assert.assertTrue(
            visitUsPage.isUpcomingEventsDisplayed(),
            "Upcoming Events link was not displayed."
        );

        Assert.assertTrue(
            visitUsPage.isCampusTourDisplayed(),
            "Schedule a Campus Tour link was not displayed."
        );

        Assert.assertTrue(
            visitUsPage.isVirtualTourDisplayed(),
            "Virtual Tour link was not displayed."
        );

        Assert.assertTrue(
            visitUsPage.isVisitUsTitleDisplayed(),
            "Visit Us page title was not displayed."
        );
    }

 // Test Case 2: Verify Computer Science department through TAMUT search
    @Test
    public void TC2_VerifyComputerScienceThroughSearch() {

        mainPage.searchFor("Computer Science");

        System.out.println("Current URL after search: " + driver.getCurrentUrl());
        System.out.println("Page title after search: " + driver.getTitle());

        System.out.println("Number of iframes: " +
            driver.findElements(org.openqa.selenium.By.tagName("iframe")).size());

        for (org.openqa.selenium.WebElement frame :
                driver.findElements(org.openqa.selenium.By.tagName("iframe"))) {
            System.out.println("Iframe URL: " + frame.getAttribute("src"));
            System.out.println("Iframe name: " + frame.getAttribute("name"));
        }

        Assert.assertTrue(
            searchResultsPage.isResultDisplayed("Computer Science"),
            "Computer Science search result was not displayed."
        );

        searchResultsPage.clickFirstResultContaining("Computer Science");

        System.out.println("TC2 Page URL: " + driver.getCurrentUrl());
        System.out.println("TC2 Page Title: " + driver.getTitle());
        java.util.List<org.openqa.selenium.WebElement> matches =
        	    driver.findElements(org.openqa.selenium.By.xpath(
        	        "//*[contains(normalize-space(text()), 'Accreditation')]"
        	    ));

        	for (org.openqa.selenium.WebElement element : matches) {
        	    System.out.println(
        	        "Accreditation element: " + element.getTagName()
        	        + " | Text: " + element.getText()
        	        + " | Link: " + element.getAttribute("href")
        	    );
        	}

        Assert.assertTrue(computerSciencePage.isAccreditationDisplayed());
        Assert.assertTrue(computerSciencePage.isFacultyDisplayed());
        Assert.assertTrue(computerSciencePage.isApplyHereDisplayed());
        Assert.assertTrue(computerSciencePage.isVisitUsDisplayed());

        computerSciencePage.clickVisitUs();

        Assert.assertTrue(visitUsPage.isUpcomingEventsDisplayed());
        Assert.assertTrue(visitUsPage.isCampusTourDisplayed());
        Assert.assertTrue(visitUsPage.isVirtualTourDisplayed());
        Assert.assertTrue(visitUsPage.isVisitUsTitleDisplayed());
    }

    // Test Case 3: Verify Computer Science department through Academics
    @Test
    public void TC3_VerifyComputerScienceThroughAcademics() {

        mainPage.clickLink("Academics");

        Assert.assertTrue(
            academicsPage.isUndergraduateProgramsDisplayed(),
            "Undergraduate Programs was not displayed."
        );

        Assert.assertTrue(
            academicsPage.isGraduateProgramsDisplayed(),
            "Graduate Programs was not displayed."
        );

        Assert.assertTrue(
            academicsPage.isDoctorateProgramDisplayed(),
            "Doctorate Program was not displayed."
        );

        Assert.assertTrue(
            academicsPage.isOnlineProgramsDisplayed(),
            "Online Programs was not displayed."
        );

        academicsPage.clickComputerScienceLearnMore();

        Assert.assertTrue(computerSciencePage.isAccreditationDisplayed());
        Assert.assertTrue(computerSciencePage.isFacultyDisplayed());
        Assert.assertTrue(computerSciencePage.isApplyHereDisplayed());
        Assert.assertTrue(computerSciencePage.isVisitUsDisplayed());

        computerSciencePage.clickVisitUs();

        Assert.assertTrue(visitUsPage.isUpcomingEventsDisplayed());
        Assert.assertTrue(visitUsPage.isCampusTourDisplayed());
        Assert.assertTrue(visitUsPage.isVirtualTourDisplayed());
        Assert.assertTrue(visitUsPage.isVisitUsTitleDisplayed());
    }

    // Test Case 4: Verify Women for A&M-Texarkana through TAMUT search
    @Test
    public void TC4_VerifyWomenPageThroughSearch() {

        mainPage.searchFor("Women");

        Assert.assertTrue(
            searchResultsPage.isResultDisplayed("Women"),
            "Women search result was not displayed."
        );

        searchResultsPage.clickFirstResultContaining("Women");

        Assert.assertTrue(
            womenPage.isScholarshipDonationDisplayed(),
            "Make a Scholarship Donation link was not displayed."
        );

        Assert.assertTrue(
            womenPage.isJoinWomenDisplayed(),
            "Join Women for A&M-Texarkana link was not displayed."
        );

        Assert.assertTrue(
            womenPage.isWomenPageTitleDisplayed(),
            "Women for A&M-Texarkana page title was not displayed."
        );
    }

    // Test Case 5: Verify navigation from Alumni to Women for A&M-Texarkana
    @Test
    public void TC5_VerifyWomenPageThroughAlumni() {

        mainPage.clickLink("Alumni & Friends");

        Assert.assertTrue(
            alumniPage.isAlumniBrickDisplayed(),
            "Order Alumni Brick link was not displayed."
        );

        Assert.assertTrue(
            alumniPage.isAlumniAssociationDisplayed(),
            "Join the Alumni Association link was not displayed."
        );

        Assert.assertTrue(
            alumniPage.isAlumniInformationDisplayed(),
            "Update Alumni Information link was not displayed."
        );

        Assert.assertTrue(
            alumniPage.isWomenForTAMUTDisplayed(),
            "Women for A&M-Texarkana link was not displayed."
        );

        alumniPage.clickWomenForTAMUT();

        Assert.assertTrue(womenPage.isScholarshipDonationDisplayed());
        Assert.assertTrue(womenPage.isJoinWomenDisplayed());
        Assert.assertTrue(womenPage.isWomenPageTitleDisplayed());
    }
}
