package pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class SearchArtistPage {

    AndroidDriver driver;
    WebDriverWait wait;

    public SearchArtistPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /* ---------------- Search Input Card ---------------- */
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='What do you want to listen to?']")
    private WebElement searchInputCard;

    /* ---------------- Search Box ---------------- */
    @AndroidFindBy(id = "com.spotify.music:id/query")
    private WebElement searchBox;

    /* ---------------- Artist Result ---------------- */
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Billie Eilish']")
    private WebElement artistResult;

    /* ---------------- Actions ---------------- */

    public void searchForArtist(String artistName) {

        // Step 1: Click search input card
        wait.until(ExpectedConditions.elementToBeClickable(searchInputCard))
            .click();

        // Step 2: Type artist name
        wait.until(ExpectedConditions.visibilityOf(searchBox))
            .sendKeys(artistName);
    }

    public boolean isArtistResultDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(artistResult))
                   .isDisplayed();
    }
}
