package stepdefinitions;

import org.testng.Assert;

import bases.Base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.SearchArtistPage;

public class SearchArtistSteps extends Base {

    SearchArtistPage searchArtistPage;

    @And("user searches for artist {string}")
    public void user_searches_for_artist(String artistName) {
        searchArtistPage = new SearchArtistPage(driver);
        searchArtistPage.searchForArtist(artistName);
    }

    @Then("artist results should be displayed")
    public void artist_results_should_be_displayed() {
        Assert.assertTrue(
            searchArtistPage.isArtistResultDisplayed(),
            "Artist result is not displayed"
        );
    }
}
