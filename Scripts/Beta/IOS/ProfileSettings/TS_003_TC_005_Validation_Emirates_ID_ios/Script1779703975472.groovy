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
String inputFirstName            = findTestData('Profile Setting E2E').getValue('First name', 3)
String inputLastName             = findTestData('Profile Setting E2E').getValue('Last name', 3)

IOSDriver iosDriver = (IOSDriver) MobileDriverFactory.getDriver()
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/headerBar/header_Profile_Icon'), 30)
Mobile.tap(findTestObject('Beta/IOS/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated1 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_app_settings'),
	5
)

if (!isNavigated1) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_app_settings'),
	30
)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_PersonalDetails'), 30)
Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_PersonalDetails'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated2 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/btn_edit_emirates_id'),
	5
)

if (!isNavigated2) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Beta/IOS/Pages/Customer Profile/tap_PersonalDetails'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/btn_edit_emirates_id'),
	30
)


Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/btn_edit_emirates_id'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened
boolean isNavigated3 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/txt_Emirates_ID'),
	5
)

if (!isNavigated3) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/btn_edit_emirates_id'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/txt_Emirates_ID'),
	30
)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/txt_scan'), 'Scan')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/txt_upload'), 'Upload')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/txt_liveliness_text'), 'Liveliness test')

Mobile.delay(1)

// ── Push passport PNG file to device ─────────────────────────────────────
String projectDir = RunConfiguration.getProjectDir()
byte[] frontBytes = new File("$projectDir/Assets/EmiratesID/emirates_id_dummy.jpg").bytes
iosDriver.pushFile('@com.google.chrome.ios/Documents/emirates_id_dummy.jpg', frontBytes)
KeywordUtil.logInfo("File pushed — size: ${frontBytes.length} bytes")
Mobile.delay(2)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/txt_upload'), 30)
Mobile.delay(2)

// ── Handle file picker (iOS) ──────────────────────────────────────────────
// handleIOSPicker: taps Browse → On My iPhone → Chrome folder → selects file
KeywordUtil.logInfo("Calling handleFilePicker for iOS")
CustomKeywords.'data.MobileFileHelper.handleFilePicker'('emirates_id_dummy.jpg', 'ios')
KeywordUtil.logInfo('File picker handled')

// ── Check if Continue is now active ──────────────────────────────────────
boolean continueActive = false
try {
	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/btn_continue'), 5)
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

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/btn_continue'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/btn_continue'), 30)
WebUI.delay(3)


Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/profile_Passport/txt_verify Review details Screen'), 'Review details')
WebUI.delay(1)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/btn_edit_emirats_id_2'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/btn_edit_emirats_id_2'), 30)
WebUI.delay(2)


// ── Enter First Name ──────────────────────────────────────────────────────
def firsttName = findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/set_txt_first_name')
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
def lastName = findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Emirates ID/set_txt_last_name')
Mobile.tap(lastName, 10)
Mobile.delay(2)

for (char j : inputLastName.toCharArray()) {
	iosDriver.switchTo().activeElement().sendKeys(String.valueOf(j))
	Thread.sleep(300)
}


Mobile.delay(1)
CustomKeywords.'data.KeyboardUtils.dismissIOSKeyboard'()
Mobile.delay(1)


Mobile.closeApplication()