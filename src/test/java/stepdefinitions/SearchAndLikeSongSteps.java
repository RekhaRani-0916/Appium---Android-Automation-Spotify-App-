package stepdefinitions;



import bases.Base;
import io.cucumber.java.en.When;
import pages.SearchAndLikeSongPage;
import io.cucumber.java.en.And;
 

public class SearchAndLikeSongSteps extends Base {
	
	SearchAndLikeSongPage searchPage;
	
	@When("user clicks on search tab")
	public void user_clicks_on_search_tab() {
		searchPage = new SearchAndLikeSongPage(driver);
		searchPage.tapSearchTab();
	}
	
	@And("user searches for song {string}")
	public void user_searches_for_song(String songName) {
		searchPage.searchForSong(songName);
	}
	
	@And("user selects the song from search results")
	public void user_selects_the_song_from_search_results() {
		searchPage.selectSongFromResults();
	}
	
	@And("user expands the song player")
	public void user_expands_the_song_player() {
		searchPage.expandSongPlayer();
	}
	
	@And("user adds the song to liked songs")
	public void user_adds_the_song_to_liked_songs() {
		searchPage.likeTheSong();
	}
	
	 

}
