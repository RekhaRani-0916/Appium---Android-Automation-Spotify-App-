package pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class DeleteSongFromPlaylistPage {

    AndroidDriver driver;
    WebDriverWait wait;

    public DeleteSongFromPlaylistPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /* -------- Your Library Tab -------- */
    @AndroidFindBy(accessibility = "Your Library, Tab 3 of 5")
    private WebElement yourLibraryTab;

    /* -------- Playlist (3rd artwork) -------- */
    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id='com.spotify.music:id/artwork'])[3]")
    private WebElement playlist;

    /* -------- Three dots (More options) -------- */
    @AndroidFindBy(uiAutomator =
        "new UiSelector().className(\"android.widget.Button\").instance(8)")
    private WebElement moreOptionsButton;

    /* -------- Remove from playlist -------- */
    @AndroidFindBy(uiAutomator =
        "new UiSelector().className(\"android.widget.Button\").instance(3)")
    private WebElement removeFromPlaylistButton;
    
    /* ----------- Check the song presence -----------------*/
    @AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id='com.spotify.music:id/row_title'])[1]")
    private WebElement firstSongTitle;


    /* -------- Actions -------- */

    public void openLibrary() {
        wait.until(ExpectedConditions.elementToBeClickable(yourLibraryTab)).click();
    }

    public void openPlaylist() {
        wait.until(ExpectedConditions.elementToBeClickable(playlist)).click();
    }

    public void deleteSongFromPlaylist() {
        wait.until(ExpectedConditions.elementToBeClickable(moreOptionsButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(removeFromPlaylistButton)).click();
    }

    public boolean isSongDeleted() {
    	try {
            // Wait for the song to disappear from the playlist
            return wait.until(ExpectedConditions.invisibilityOf(firstSongTitle));
        } catch (Exception e) {
            return false;
        }
    }
}
