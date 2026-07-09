import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

not_run: Mobile.callTestCase(findTestCase('Beta/Android/Savings Account/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

// ── Driver setup ──────────────────────────────────────────────────────────
AndroidDriver androidDriver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

// ── Variables for validation ──────────────────────────────────────────────
String inputFirstName = findTestData('Profile Setting E2E').getValue('First name', 3)

String inputLastName = findTestData('Profile Setting E2E').getValue('Last name', 3)

String scanUploadPassport = 'Scan/Upload passport'

String verifyPassportScreen = 'Passport'

String livelinessTest = 'Liveliness test'

String verifyReviewDetailsScreen = 'Review details'

// ── Navigate to Passport screen ───────────────────────────────────────────
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Customer Profile/tap_PersonalDetails'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Customer Profile/tap_PersonalDetails'), 30)

WebUI.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/profile_Passport/btn_passport_Edit icon'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/profile_Passport/btn_passport_Edit icon'), 30)

WebUI.delay(2)

// ── Verify passport screen elements ──────────────────────────────────────
Mobile.verifyElementText(findTestObject('Beta/Android/Pages/profile_Passport/txt_verify passport screen'), verifyPassportScreen)

WebUI.delay(1)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/profile_Passport/txt_get scan or upload passport instruction'), 
    scanUploadPassport)

WebUI.delay(1)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/profile_Passport/txt_verify Liveliness test'), livelinessTest)

WebUI.delay(1)

// ── Push passport PNG file to device ─────────────────────────────────────
String projectDir = RunConfiguration.getProjectDir()

byte[] frontBytes = new File("$projectDir/Assets/PassportImages/passport_front.png").bytes

androidDriver.pushFile('/sdcard/Download/passport_front.png', frontBytes)

KeywordUtil.logInfo("File pushed — size: $frontBytes.length bytes")

WebUI.delay(2)

// ── Tap Upload icon ───────────────────────────────────────────────────────
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/profile_Passport/btn_upload icon'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/profile_Passport/btn_upload icon'), 30)

WebUI.delay(3)

// ── Handle file picker ────────────────────────────────────────────────────
KeywordUtil.logInfo('Calling handleFilePicker for Android')

CustomKeywords.'data.MobileFileHelper.handleFilePicker'('passport_front.png', 'android')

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
        androidDriver.pressKey(new KeyEvent(AndroidKey.BACK))

        WebUI.delay(2)

        KeywordUtil.logInfo('Pressed Back from viewer')
    }
    catch (Exception e) {
        KeywordUtil.logInfo("Back press failed: $e.message")
    } 
}

// ── Tap Continue ──────────────────────────────────────────────────────────
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/profile_Passport/btn_Continue'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/profile_Passport/btn_Continue'), 30)

WebUI.delay(3)

// ── Review details Screen ─────────────────────────────────────────────────
Mobile.verifyElementText(findTestObject('Beta/Android/Pages/profile_Passport/txt_verify Review details Screen'), verifyReviewDetailsScreen)

WebUI.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/profile_Passport/btn_Review Details_Edit icon'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/profile_Passport/btn_Review Details_Edit icon'), 30)

WebUI.delay(2)

// ── Enter First Name ──────────────────────────────────────────────────────
def firsttName = findTestObject('Beta/Android/Pages/profile_Passport/txt_input_First name Review Details')

Mobile.tap(firsttName, 10)

Mobile.delay(2)

for (int j = 0; j < inputFirstName.length(); j++) {
    androidDriver.executeScript('mobile: type', [('text') : String.valueOf(inputFirstName.charAt(j))])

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
def lastName = findTestObject('Beta/Android/Pages/profile_Passport/btn_Last name_Review Details')

Mobile.tap(lastName, 10)

Mobile.delay(2)

for (int i = 0; i < inputLastName.length(); i++) {
    androidDriver.executeScript('mobile: type', [('text') : String.valueOf(inputLastName.charAt(i))])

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

