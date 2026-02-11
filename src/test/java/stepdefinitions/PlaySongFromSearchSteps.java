package stepdefinitions;

import org.testng.Assert;

import bases.Base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.PlaySongFromSearchPage;

public class PlaySongFromSearchSteps extends Base {

    PlaySongFromSearchPage playSongPage;

    public PlaySongFromSearchSteps() {
        playSongPage = new PlaySongFromSearchPage(driver);
    }

    @And("user selects the first song")
    public void user_selects_the_first_song() {
        playSongPage.selectFirstSong();
    }

    @Then("song should start playing")
    public void song_should_start_playing() {
        Assert.assertTrue(
                playSongPage.isSongPlaying(),
                "Song did not start playing"
        );
    }
}
