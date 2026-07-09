import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import mobile.DriverManager as DriverManager
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable

not_run: WebUI.callTestCase(findTestCase('Test Cases/Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

String inputFirstName = findTestData('Profile Setting E2E').getValue('First name', 3)

String inputLastName = findTestData('Profile Setting E2E').getValue('Last name', 3)

AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.delay(3)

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

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Customer Profile/tap_PersonalDetails'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Customer Profile/tap_PersonalDetails'), 30)

boolean isNavigated2 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/btn_edit_emirates'), 
    5)

if (!(isNavigated2)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Beta/Android/Pages/Customer Profile/tap_PersonalDetails'), 30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/btn_edit_emirates'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/btn_edit_emirates'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/btn_edit_emirates'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened 
boolean isNavigated3 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/txt_title_Emirates'), 
    5)

if (!(isNavigated3)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/btn_edit_emirates'), 
        30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/txt_title_Emirates'), 
    30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/txt_Scan'), 
    'Scan')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/txt_upload'), 
    'Upload')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/txt_liveliness_test'), 
    'Liveliness test')

Mobile.delay(1)

// ── Push passport PNG file to device ─────────────────────────────────────
String projectDir = RunConfiguration.getProjectDir()

byte[] frontBytes = new File("$projectDir/Assets/EmiratesID/emirates_id_dummy.jpg").bytes

driver.pushFile('/sdcard/Download/emirates_id_dummy.jpg', frontBytes)

KeywordUtil.logInfo("File pushed — size: $frontBytes.length bytes")

WebUI.delay(2)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/txt_upload'), 30)

Mobile.delay(2)

// ── Handle file picker ────────────────────────────────────────────────────
KeywordUtil.logInfo('Calling handleFilePicker for Android')

CustomKeywords.'data.MobileFileHelper.handleFilePicker'('emirates_id_dummy.jpg', 'android')

KeywordUtil.logInfo('File picker handled')

// ── Check if Continue is now active ──────────────────────────────────────
boolean continueActive = false

try {
    Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/profile_Passport/btn_Continue'), 5)

    continueActive = true

    KeywordUtil.logInfo('Continue button is active — upload successful')
}
catch (Exception e) {
    KeywordUtil.logInfo('Continue not active — app may have opened image in viewer')
} 

// ── If image opened in viewer press Back ──────────────────────────────────
if (!(continueActive)) {
    try {
        driver.pressKey(new KeyEvent(AndroidKey.BACK))

        WebUI.delay(2)

        KeywordUtil.logInfo('Pressed Back from viewer')
    }
    catch (Exception e) {
        KeywordUtil.logInfo("Back press failed: $e.message")
    } 
}

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/profile_Passport/btn_Continue'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/profile_Passport/btn_Continue'), 30)

WebUI.delay(3)

// ── Review details Screen ─────────────────────────────────────────────────
Mobile.verifyElementText(findTestObject('Beta/Android/Pages/profile_Passport/txt_verify Review details Screen'), 'Review details')

WebUI.delay(1)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/btn_edit_emirates_2'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/btn_edit_emirates_2'), 
    30)

Mobile.delay(2)

def firsttName = findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/set_txt_first_name')

Mobile.tap(firsttName, 10)

Mobile.delay(2)

for (int j = 0; j < inputFirstName.length(); j++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(inputFirstName.charAt(j))])

    Thread.sleep(300)
}

Mobile.delay(1)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    println('Keyboard already hidden or not supported: ' + e.getMessage())
} 

Mobile.delay(1)

// ── Enter Last Name ───────────────────────────────────────────────────────
def lastName = findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Emirates_ID/set_txt_last_name')

Mobile.tap(lastName, 10)

Mobile.delay(2)

for (int i = 0; i < inputLastName.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(inputLastName.charAt(i))])

    Thread.sleep(300)
}

Mobile.delay(1)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    println('Keyboard already hidden or not supported: ' + e.getMessage())
} 

Mobile.delay(1)

Mobile.closeApplication()

