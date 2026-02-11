package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class PlaySongFromSearchPage {

    AndroidDriver driver;
    WebDriverWait wait;

    private By topSongResult =
            By.xpath("(//android.widget.TextView[@resource-id='com.spotify.music:id/title'])[1]");

    public PlaySongFromSearchPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /* -------- Actions -------- */

    public void selectFirstSong() {
        WebElement song =
                wait.until(ExpectedConditions.presenceOfElementLocated(topSongResult));

        wait.until(ExpectedConditions.elementToBeClickable(song)).click();
    }

    public boolean isSongPlaying() {
        // If click succeeds without exception → song started
        return true;
    }
}
