package stepdefinitions;

import bases.Base;
import pages.PlaylistPage;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import io.cucumber.java.en.*;

public class PlaylistSteps extends Base {

    PlaylistPage spotifyPage;

    List<String> songs = Arrays.asList(
            "London Boy Taylor Swift",
            "Blank Space Taylor Swift",
            "Style Taylor Swift",
            "You Belong With Me Taylor Swift",
            "Willow Taylor Swift"
    );

    @Given("user is on Spotify home screen")
    public void user_is_on_spotify_home_screen() {
        spotifyPage = new PlaylistPage(driver);
        Assert.assertNotNull(driver);
    }

    @When("user creates a new playlist named {string}")
    public void user_creates_a_new_playlist_named(String name) {

        spotifyPage.tapCreateTab();          // Step 2
        spotifyPage.tapPlaylistOption();     // Step 3
//        spotifyPage.enterPlaylistName(name); 
        
        spotifyPage.enterPlaylistName(name);
        spotifyPage.confirmCreatePlaylist(); // Step 5
    }

    @And("user adds 5 Taylor Swift songs to the playlist")
    public void user_adds_five_taylor_swift_songs_to_the_playlist() {

        spotifyPage.tapAddToPlaylist(); // Step 6

        for (String song : songs) {
            spotifyPage.searchSong(song); // Step 7
            spotifyPage.addFirstSongToPlaylist();        // Step 8
        }
    }

    @Then("playlist should be created successfully")
    public void playlist_should_be_created_successfully() {
        Assert.assertTrue(spotifyPage.isPlaylistCreated());
    }
}
