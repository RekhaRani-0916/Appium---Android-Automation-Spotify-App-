package stepdefinitions;

import bases.Base;
import pages.BottomNavigationPage;
import org.testng.Assert;
import io.cucumber.java.en.*;

public class BottomNavigationSteps extends Base {

    BottomNavigationPage bottomNavigationPage;

    @Then("Search screen should be displayed")
    public void search_screen_should_be_displayed() {
        bottomNavigationPage = new BottomNavigationPage(driver);

        Assert.assertTrue(
                bottomNavigationPage.isSearchScreenDisplayed(),
                "Search screen is not displayed"
        );
    }

    @When("user clicks on Your Library tab")
    public void user_clicks_on_your_library_tab() {
        bottomNavigationPage.clickYourLibraryTab();
    }

    @Then("Library screen should be displayed")
    public void library_screen_should_be_displayed() {
        Assert.assertTrue(
                bottomNavigationPage.isLibraryScreenDisplayed(),
                "Library screen is not displayed"
        );
    }
}
