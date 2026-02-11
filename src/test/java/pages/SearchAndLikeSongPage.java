package pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.AppiumBy;


public class SearchAndLikeSongPage {
	
	AndroidDriver driver;
	WebDriverWait wait;
	
	public SearchAndLikeSongPage(AndroidDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
	}
	
	
	/* ----------------- Bottom Nav : Search --------------- */
	
	@AndroidFindBy(accessibility = "Search, Tab 2 of 5")
	private WebElement searchTab;
	
	/* ------------------------ Search Input Card ---------------------- */
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='What do you want to listen to?']")
	private WebElement searchInputCard;
	
	/* -------------------- Search Box -------------------- */
	
	@AndroidFindBy(id = "com.spotify.music:id/query")
	private WebElement searchInput;
	
	/* --------------------- Search Result : Song --------------------- */
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.spotify.music:id/title' and @text='Kill Bill']")
	private WebElement killBillSong;

	
	/* ------------------------ Mini Player (Expand) -------------- */
	
	@AndroidFindBy(id = "com.spotify.music:id/cover_image")
	private WebElement miniPlayer;
	
	/* ---------------------- Like / Add Button ---------------------*/
	
	@AndroidFindBy(accessibility = "Add item")
	private WebElement likeButton;
	
	
	/* --------------------- Page Actions --------------------- */
	
	
	public void tapSearchTab() {
		wait.until(ExpectedConditions.elementToBeClickable(searchTab)).click();
	}
	
	public void openSearchInput() {
		wait.until(ExpectedConditions.elementToBeClickable(searchInputCard));
		searchInputCard.click();
	}
	
	public void searchForSong(String songName) {
		
		openSearchInput();
		
		wait.until(ExpectedConditions.visibilityOf(searchInput));
		searchInput.clear();
		searchInput.sendKeys(songName);
	}
	
	public void selectSongFromResults() {
		wait.until(ExpectedConditions.elementToBeClickable(killBillSong)).click();
	}
	
	public void expandSongPlayer() {
		wait.until(ExpectedConditions.elementToBeClickable(miniPlayer)).click();
	}
	
//	public void likeTheSong() {
//		wait.until(ExpectedConditions.elementToBeClickable(likeButton)).click();
//	}
	
	public void likeTheSong() {
	    if (driver.findElements(AppiumBy.accessibilityId("Add item")).size() > 0) {
	        driver.findElement(AppiumBy.accessibilityId("Add item")).click();
	        System.out.println("Song added to liked songs");
	    } else {
	        System.out.println("Song already liked, skipping add action");
	    }
	}

	
	 

}
