\# 📱 Appium Android Automation Framework – Spotify App



---



\## 📌 Project Overview



This project is a robust \*\*Android mobile automation framework\*\* built using \*\*Appium + Java + TestNG\*\*, designed to automate real user workflows on the \*\*Spotify Android application\*\*.



The framework follows industry-standard automation design principles such as:



\- Page Object Model (POM)

\- TestNG-based execution

\- Modular architecture

\- Reusable driver setup

\- Structured reporting

\- Emulator-based execution



The tests were executed on an \*\*Android Virtual Device (AVD)\*\* using \*\*Android Studio Emulator\*\*.



---



\## 🏗️ Framework Architecture



\### ✅ Page Object Model (POM)

\- Each screen is represented as a separate Java class

\- UI interactions are encapsulated

\- Improves maintainability and scalability



\### ✅ Driver Configuration (Base Class)



The framework uses `UiAutomator2Options` for Android configuration:



```java

options.setPlatformName("Android");

options.setDeviceName("emulator-5554");

options.setAutomationName("UiAutomator2");

options.setAppPackage("com.spotify.music");

options.setAppActivity("com.spotify.music.MainActivity");

options.setNoReset(true);

```



\- Uses `UiAutomator2`

\- Connects to Appium server at:

&nbsp; ```

&nbsp; http://127.0.0.1:4723/wd/hub

&nbsp; ```

\- Includes implicit wait configuration

\- Implements hard failure handling if session creation fails



---



\### ✅ Hooks Implementation

\- Centralized driver initialization

\- Proper teardown after execution

\- Clean session management



---



\### ✅ Reporting

\- Extent Report integration

\- Structured execution logs

\- Clear pass/fail visibility



---



\## 📂 Project Structure



```

src/test/java

&nbsp;├── bases              → Driver setup \& configuration

&nbsp;├── hooks              → Setup \& teardown logic

&nbsp;├── pages              → Page Object classes

&nbsp;├── runner             → TestNG runner configuration

&nbsp;├── stepdefinitions    → Test steps implementation

&nbsp;├── utils              → Reporting \& utility classes



src/test/resources

&nbsp;└── features           → Gherkin feature files



pom.xml                 → Maven dependency management

```



---



\## 🧪 Automated Test Scenarios



\### 🎵 Playlist Automation

\- Create playlist "Taylor Swift Automation"

\- Add 5 Taylor Swift songs

\- Validate playlist creation



\### ❤️ Like Song From Search

\- Search for song "Kill Bill"

\- Select from results

\- Add to liked songs



\### 🔍 Search Artist

\- Search for artist "Billie Eilish"

\- Validate artist results



\### 📂 Bottom Navigation

\- Navigate between Home, Search, and Library tabs

\- Validate screen transitions



\### ▶ Play Song From Search

\- Search for "Prisoner"

\- Select first result

\- Validate playback starts



\### 🗑 Delete Song From Playlist

\- Open playlist

\- Delete selected song

\- Validate removal



\### ⏯ Pause \& Resume Playback

\- Play song

\- Pause

\- Resume

\- Validate playback continuation



---



\## ⚙️ Tech Stack



\- Java 21

\- Appium

\- AndroidDriver

\- UiAutomator2

\- TestNG

\- Maven

\- Extent Reports

\- Android Studio Emulator

\- Appium Inspector

\- Appium Server



---



\## 🚀 Execution Prerequisites



Before running tests:



1\. Install Android Studio

2\. Create Android Virtual Device (AVD)

3\. Start Emulator

4\. Start Appium Server

5\. Ensure Spotify app is installed

6\. Verify device name matches:



```

emulator-5554

```



---



\## ▶ How to Execute



Clone repository:



```bash

git clone https://github.com/RekhaRani-0916/Appium---Android-Automation-Spotify-App-.git

```



Navigate to project:



```bash

cd Appium---Android-Automation-Spotify-App-

```



Run tests:



```bash

mvn clean test

```



---





\## 👩‍💻 Author



\*\*Rekha Rani\*\*  

SDET | Automation Engineer  

Selenium | Appium | Java | TestNG | BDD | Maven  



---



