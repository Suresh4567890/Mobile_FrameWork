import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import io.appium.java_client.ios.IOSDriver as IOSDriver
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import io.appium.java_client.AppiumDriver as AppiumDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import org.openqa.selenium.WebElement as WebElement

Mobile.callTestCase(findTestCase('Beta/IOS/Savings Account/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

// ── Driver setup ──────────────────────────────────────────────────────────
IOSDriver iosDriver = (IOSDriver) MobileDriverFactory.getDriver()

// ── Variables for validation ──────────────────────────────────────────────
String inputFirstName            = findTestData('Profile Setting E2E').getValue('First name', 3)
String inputLastName             = findTestData('Profile Setting E2E').getValue('Last name', 3)
String scanUploadPassport        = 'Scan/Upload passport'
String verifyPassportScreen      = 'Passport'
String livelinessTest            = 'Liveliness test'
String verifyReviewDetailsScreen = 'Review details'

// ── Navigate to Passport screen ───────────────────────────────────────────
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/headerBar/header_Profile_Icon'), 30)
Mobile.tap(findTestObject('Beta/IOS/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_PersonalDetails'), 30)
Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_PersonalDetails'), 30)
WebUI.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/profile_Passport/btn_passport_Edit icon'), 30)
Mobile.tap(findTestObject('Beta/IOS/Pages/profile_Passport/btn_passport_Edit icon'), 30)
WebUI.delay(2)

// ── Verify passport screen elements ──────────────────────────────────────
Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/profile_Passport/txt_verify passport screen'), verifyPassportScreen)
WebUI.delay(1)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/profile_Passport/txt_get scan or upload passport instruction'), scanUploadPassport)
WebUI.delay(1)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/profile_Passport/txt_verify Liveliness test'), livelinessTest)
WebUI.delay(1)

// ── Push passport PNG file to device ─────────────────────────────────────
// Pushing to Chrome's sandbox — appears as On My iPhone → Chrome folder in Files picker
String projectDir = RunConfiguration.getProjectDir()
byte[] frontBytes = new File("$projectDir/Assets/PassportImages/passport_front.png").bytes
iosDriver.pushFile('@com.google.chrome.ios/Documents/passport_front.png', frontBytes)
KeywordUtil.logInfo("File pushed — size: ${frontBytes.length} bytes")
WebUI.delay(2)

// ── Tap Upload icon ───────────────────────────────────────────────────────
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/profile_Passport/btn_upload icon'), 30)
Mobile.tap(findTestObject('Beta/IOS/Pages/profile_Passport/btn_upload icon'), 30)
WebUI.delay(3)

// ── Handle file picker (iOS) ──────────────────────────────────────────────
// handleIOSPicker: taps Browse → On My iPhone → Chrome folder → selects file
KeywordUtil.logInfo("Calling handleFilePicker for iOS")
CustomKeywords.'data.MobileFileHelper.handleFilePicker'('passport_front.png', 'ios')
KeywordUtil.logInfo('File picker handled')

// ── Check if Continue is now active ──────────────────────────────────────
boolean continueActive = false
try {
	Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/profile_Passport/btn_Continue'), 5)
	continueActive = true
	KeywordUtil.logInfo('Continue button is active — upload successful')
} catch (Exception e) {
	KeywordUtil.logInfo('Continue not active — app may have opened image in viewer')
}

// ── If image opened in viewer, navigate back using iOS driver ─────────────
if (!continueActive) {
	try {
		iosDriver.navigate().back()
		WebUI.delay(2)
		KeywordUtil.logInfo('Navigated back from viewer on iOS')
	} catch (Exception e) {
		KeywordUtil.logInfo("Back navigation failed: ${e.message}")
	}
}

// ── Tap Continue ──────────────────────────────────────────────────────────
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/profile_Passport/btn_Continue'), 30)
Mobile.tap(findTestObject('Beta/IOS/Pages/profile_Passport/btn_Continue'), 30)
WebUI.delay(3)

// ── Review details Screen ─────────────────────────────────────────────────
Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/profile_Passport/txt_verify Review details Screen'), verifyReviewDetailsScreen)
WebUI.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/profile_Passport/btn_Review Details_Edit icon'), 30)
Mobile.tap(findTestObject('Beta/IOS/Pages/profile_Passport/btn_Review Details_Edit icon'), 30)
WebUI.delay(2)

// ── Enter First Name ──────────────────────────────────────────────────────
def firsttName = findTestObject('Beta/IOS/Pages/profile_Passport/txt_input_First name Review Details')
Mobile.tap(firsttName, 10)
Mobile.delay(2)

Mobile.delay(2)

for (char i : inputFirstName.toCharArray()) {
	iosDriver.switchTo().activeElement().sendKeys(String.valueOf(i))
	Thread.sleep(300)
}

Mobile.delay(1)
CustomKeywords.'data.KeyboardUtils.dismissIOSKeyboard'()

// ── Enter Last Name ───────────────────────────────────────────────────────
def lastName = findTestObject('Beta/IOS/Pages/profile_Passport/txt_input_Last name Review Details')
Mobile.tap(lastName, 10)
Mobile.delay(2)

for (char j : inputLastName.toCharArray()) {
	iosDriver.switchTo().activeElement().sendKeys(String.valueOf(j))
	Thread.sleep(300)
}


Mobile.delay(1)
CustomKeywords.'data.KeyboardUtils.dismissIOSKeyboard'()
Mobile.delay(1)