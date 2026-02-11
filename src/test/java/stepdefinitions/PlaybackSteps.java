package stepdefinitions;

import io.cucumber.java.en.*;
 
import pages.PlaybackPage;
 
import bases.Base;
import org.testng.Assert;


public class PlaybackSteps extends Base {

    PlaybackPage playerPage;

    @Given("user plays a song from search")
    public void user_plays_a_song_from_search() {
    	playerPage = new PlaybackPage(driver);       
    			
        // Song is already started from previous steps or reusable search steps
        // No action needed here if song is already playing
    }

    @When("user pauses the song")
    public void user_pauses_the_song() {
        playerPage.pauseSong();
    }

    @And("user resumes the song")
    public void user_resumes_the_song() {
        playerPage.resumeSong();
    }

    @Then("song should continue playing")
    public void song_should_continue_playing() {
        Assert.assertTrue(playerPage.isSongPlaying(), "Song is not playing");
    }
}
