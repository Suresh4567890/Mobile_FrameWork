import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable

not_run: WebUI.callTestCase(findTestCase('Test Cases/Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated1 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    5)

if (!(isNavigated1)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_app_settings'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_app_settings'), 30)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated2 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_language'), 
    5)

if (!(isNavigated2)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_app_settings'), 30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_language'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_terms_and_condition'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_terms_and_condition'), 30)

Mobile.delay(8)

println('T&C page loaded')

// Step 5: Try multiple back navigation methods
// Method 1: Swipe from left edge (Android back gesture)
try {
    driver.executeScript('mobile: swipeGesture', [('left') : 0, ('top') : 500, ('width') : 400, ('height') : 100, ('direction') : 'right'
            , ('percent') : 0.90])

    Mobile.delay(3)

    println('Method 1 executed: left edge swipe')
}
catch (Exception e) {
    println('Method 1 failed: ' + e.getMessage())
} 

// Check if back navigation worked after Method 1
boolean isBack = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_terms_and_condition'), 
    5)

if (!(isBack)) {
    println('Method 1 did not navigate back, trying Method 2...')

    // Method 2: pressBack
    try {
        Mobile.pressBack()

        Mobile.delay(3)

        println('Method 2 executed: pressBack')
    }
    catch (Exception e) {
        println('Method 2 failed: ' + e.getMessage())
    } 
    
    // Check again
    isBack = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_terms_and_condition'), 
        5)
}

if (!(isBack)) {
    println('Method 2 did not navigate back, trying Method 3...')

    // Method 3: pressBack twice (browser sometimes needs two presses)
    try {
        Mobile.pressBack()

        Mobile.delay(2)

        Mobile.pressBack()

        Mobile.delay(3)

        println('Method 3 executed: double pressBack')
    }
    catch (Exception e) {
        println('Method 3 failed: ' + e.getMessage())
    } 
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_terms_and_condition'), 
    15)

// ✅ Verify App Settings header text
String headerText = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/txt_AppSettings_header'), 
    10)

println("Header text: '$headerText'")

assert headerText == 'App settings'

println(' App Settings header is correct')

