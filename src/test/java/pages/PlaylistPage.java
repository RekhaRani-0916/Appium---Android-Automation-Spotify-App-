package pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class PlaylistPage {

    AndroidDriver driver;
    WebDriverWait wait;

    public PlaylistPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /* -------- Bottom Create Tab -------- */
    @AndroidFindBy(accessibility = "Create, Tab 5 of 5")
    private WebElement createTab;

    /* -------- Playlist Option -------- */
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Playlist']")
    private WebElement playlistOption;

    /* -------- Playlist Name Field -------- */
//    @AndroidFindBy(id = "com.spotify.music:id/edit_text")
//    private WebElement playlistNameField;

    /* -------- Create Button -------- */
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Create']")
    private WebElement createButton;

    /* -------- Add to this playlist -------- */
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Add')]")
    private WebElement addToPlaylistButton;

    /* -------- Search Field -------- */
    @AndroidFindBy(id = "com.spotify.music:id/search_placeholder")
    private WebElement searchButton;
    
    /*-------------Search input field ------------*/
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement searchInput;

    /* -------- Add Song (+) -------- */
    @AndroidFindBy(xpath = "//android.widget.ImageButton[contains(@content-desc,'Add')]")
    private WebElement addSongPlusButton;

    /* ================= ACTIONS ================= */

    public void tapCreateTab() {
        wait.until(ExpectedConditions.elementToBeClickable(createTab)).click();
    }

    public void tapPlaylistOption() {
        wait.until(ExpectedConditions.elementToBeClickable(playlistOption)).click();
    }

    public void enterPlaylistName(String name) {
        
    	WebElement activeInput = driver.switchTo().activeElement();
    	activeInput.clear();
    	activeInput.sendKeys(name);
    }

    public void confirmCreatePlaylist() {
        wait.until(ExpectedConditions.elementToBeClickable(createButton)).click();
    }

    public void tapAddToPlaylist() {
        wait.until(ExpectedConditions.elementToBeClickable(addToPlaylistButton)).click();
    }

    public void searchSong(String songName) {
        
    	wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    	
    	wait.until(ExpectedConditions.visibilityOf(searchInput));
    	
    	searchInput.clear();
    	
    	searchInput.sendKeys(songName);
    }

    public void addFirstSongToPlaylist() {
        wait.until(ExpectedConditions.elementToBeClickable(addSongPlusButton)).click();
    }

    public boolean isPlaylistCreated() {
        return addToPlaylistButton.isDisplayed();
    }
}
