# 📱 Appium Android Automation Framework – Spotify App

## 📌 Project Overview

This project is a robust end-to-end **Android mobile automation framework** built using **Appium with Java and TestNG** to automate real user workflows on the **Spotify Android application**.

The framework is designed following industry best practices such as:

- Page Object Model (POM)
- Reusable utility classes
- Modular architecture
- Structured reporting
- Clean driver lifecycle management
- Emulator-based execution

### ✔ Automated User Journeys

- Create playlist and add multiple songs
- Like a song from search results
- Search for artists
- Navigate between bottom tabs
- Play song from search results
- Delete song from playlist
- Pause and resume playback

---

## 🏗️ Framework Architecture

### ✅ Page Object Model (POM)
- Each app screen is represented as a dedicated Java class
- UI elements and actions are encapsulated
- Improves maintainability and scalability

### ✅ Driver Configuration (Base Class)
- Uses `UiAutomator2Options` for Android capabilities
- Configured for emulator execution
- Connects to Appium server at:

```bash
http://127.0.0.1:4723/wd/hub
```

- Includes implicit wait configuration
- Implements hard failure handling if session initialization fails

### ✅ Hooks Implementation
- Centralized driver initialization
- Proper teardown after execution
- Clean session lifecycle management

### ✅ Test Execution (TestNG)
- TestNG used as execution engine
- Supports scalable test design
- Structured test runner configuration

### ✅ Reporting
- Integrated Extent Reports
- Detailed HTML execution reports
- Step-level logging with pass/fail visibility

---

## 📂 Project Structure

```
src/test/java
 ├── bases              → Android driver setup & configuration
 ├── hooks              → Setup & teardown logic
 ├── pages              → Page Object classes
 ├── runner             → TestNG runner configuration
 ├── stepdefinitions    → Test steps implementation
 ├── utils              → Reporting & utility classes

src/test/resources
 └── features           → Gherkin feature files

pom.xml                 → Maven dependency management
```

---

## 🧪 Automated Test Scenarios

### 🔹 Playlist Automation
- Create playlist "Taylor Swift Automation"
- Add 5 Taylor Swift songs
- Validate playlist creation

### 🔹 Like Song From Search
- Search for song "Kill Bill"
- Select from results
- Add to liked songs

### 🔹 Search Artist
- Search for artist "Billie Eilish"
- Validate artist results

### 🔹 Bottom Navigation
- Navigate between Home, Search, and Library tabs
- Validate screen transitions

### 🔹 Play Song From Search
- Search for "Prisoner"
- Select first result
- Validate playback starts

### 🔹 Delete Song From Playlist
- Open playlist
- Delete selected song
- Validate removal

### 🔹 Pause & Resume Playback
- Play song
- Pause playback
- Resume playback
- Validate song continues playing

---

## ⚙️ Tech Stack

- Java 21
- Appium
- AndroidDriver
- UiAutomator2
- TestNG
- Maven
- Extent Reports
- Android Studio Emulator
- Appium Inspector
- Appium Server

---

## 🚀 Execution Prerequisites

Before running tests:

1. Install Android Studio
2. Create Android Virtual Device (AVD)
3. Start Emulator (device name: `emulator-5554`)
4. Start Appium Server
5. Ensure Spotify app is installed

---

## ▶ How to Execute

Clone the repository:

```bash
git clone https://github.com/RekhaRani-0916/Appium---Android-Automation-Spotify-App-.git
```

Navigate to project directory:

```bash
cd Appium---Android-Automation-Spotify-App-
```

Run tests:

```bash
mvn clean test
```

---

## 📊 Reporting

After execution:

- ExtentReport.html is generated
- Provides detailed execution logs
- Displays step-level status and results

---

## 💡 Key Highlights

✔ Real Android app automation (Spotify)  
✔ Emulator-based execution  
✔ UiAutomator2 configuration  
✔ Structured POM framework  
✔ Modular & scalable design  
✔ Clean driver lifecycle handling  
✔ Professional Git version control  

---

## 👩‍💻 Author

**Rekha Rani**  
SDET | Automation Engineer  
Selenium | Appium | Java | TestNG | BDD | Maven  
