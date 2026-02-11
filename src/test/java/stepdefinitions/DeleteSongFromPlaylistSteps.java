package stepdefinitions;

import org.testng.Assert;

import bases.Base;
import io.cucumber.java.en.*;
import pages.DeleteSongFromPlaylistPage;

public class DeleteSongFromPlaylistSteps extends Base {

    DeleteSongFromPlaylistPage deletePage;

    @And("user opens the playlist {string}")
    public void user_opens_the_playlist(String playlistName) {
        deletePage = new DeleteSongFromPlaylistPage(driver);
        deletePage.openLibrary();
        deletePage.openPlaylist();
    }

    @When("user deletes a song from the playlist")
    public void user_deletes_a_song_from_the_playlist() {
        deletePage.deleteSongFromPlaylist();
    }

    @Then("the song should be deleted successfully from the playlist")
    public void the_song_should_be_deleted_successfully_from_the_playlist() {
        Assert.assertTrue(
                deletePage.isSongDeleted(),
                "Song was not deleted from playlist"
        );
    }
}
