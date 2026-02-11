package pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class BottomNavigationPage {

    AndroidDriver driver;
    WebDriverWait wait;

    public BottomNavigationPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /* -------- Bottom Tabs -------- */

    @AndroidFindBy(accessibility = "Search, Tab 2 of 5")
    private WebElement searchTab;

    @AndroidFindBy(accessibility = "Your Library, Tab 3 of 5")
    private WebElement yourLibraryTab;

    /* -------- Screen Identifiers -------- */

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Search']")
    private WebElement searchHeader;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your Library']")
    private WebElement libraryHeader;

    /* -------- Actions -------- */

    public void clickSearchTab() {
        wait.until(ExpectedConditions.elementToBeClickable(searchTab)).click();
    }

    public void clickYourLibraryTab() {
        wait.until(ExpectedConditions.elementToBeClickable(yourLibraryTab)).click();
    }

    public boolean isSearchScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(searchHeader)).isDisplayed();
    }

    public boolean isLibraryScreenDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(libraryHeader)).isDisplayed();
    }
}
