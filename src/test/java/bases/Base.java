//package bases;
//
//import java.net.URL;
//import java.time.Duration;
//
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.options.UiAutomator2Options;
//
//public class Base {
//	
//	protected static AndroidDriver driver;
//	
//	public void initializeDriver() {
//		try {
//			UiAutomator2Options options = new UiAutomator2Options();
//			
//			options.setPlatformName("Android");
//			options.setDeviceName("emulator-5554");
//			options.setAutomationName("UiAutomator2");
//			options.setAppPackage("com.spotify.music");
//			options.setAppActivity("com.spotify.music.MainActivity");
//			options.setNoReset(true);
//			
//			driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
//			
//			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//	
//	public void quitDriver() {
//		if (driver != null) {
//			driver.quit();
//		}
//	}
//	
//
//}


package bases;

import java.net.URL;
import java.time.Duration;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Base {

    protected static AndroidDriver driver;

    public static void initializeDriver() {
        try {
            UiAutomator2Options options = new UiAutomator2Options();

            options.setPlatformName("Android");
            options.setDeviceName("emulator-5554");
            options.setAutomationName("UiAutomator2");
            options.setAppPackage("com.spotify.music");
            options.setAppActivity("com.spotify.music.MainActivity");
            options.setNoReset(true);

            driver = new AndroidDriver(
                    new URL("http://127.0.0.1:4723/wd/hub"),
                    options
            );

            // 🔴 HARD FAIL if session was not created
            if (driver == null) {
                throw new RuntimeException("Appium session failed. Driver is null.");
            }

            driver.manage()
                  .timeouts()
                  .implicitlyWait(Duration.ofSeconds(10));

        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize Appium driver", e);
        }
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
