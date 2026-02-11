package pages;

import org.openqa.selenium.WebElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PlaybackPage {

    AndroidDriver driver;
    WebDriverWait wait;

    public PlaybackPage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    // Play / Pause button (same button toggles)
    @AndroidFindBy(id = "com.spotify.music:id/play_pause_button")
    private WebElement playPauseButton;

    // Playback progress bar (used to validate playback)
    @AndroidFindBy(id = "com.spotify.music:id/progress_bar")
    private WebElement progressBar;

    public void pauseSong() {
        playPauseButton.click();
    }

    public void resumeSong() {
        playPauseButton.click();
    }

    public boolean isSongPlaying() {
        return progressBar.isDisplayed();
    }
}
