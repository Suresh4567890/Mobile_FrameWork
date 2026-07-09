import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.interactions.Actions as Actions
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import io.appium.java_client.ios.IOSDriver as IOSDriver
import org.openqa.selenium.By as By
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent

// Excel File Path
String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

//def ExcelEmail = findTestData('Profile Setting E2E').getValue('Email', 1)

// ── Driver setup ──────────────────────────────────────────────────────────
IOSDriver iosDriver = (IOSDriver) MobileDriverFactory.getDriver()


Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)

try {
	Mobile.tap(findTestObject('Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)
} catch(Exception e) {
	
}

// verify profile navigatioj

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated = Mobile.waitForElementPresent(
	findTestObject('Beta/IOS/Pages/Customer Profile/tap_PersonalDetails'),
	5
)
 
if (!isNavigated) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'),
		30
	)
	Mobile.delay(3)
}

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_PersonalDetails'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_PersonalDetails'), 30)

Mobile.delay(3)

// ios 
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt Existing_Address'), 30)

String get_Exist_Address = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt Existing_Address'), 10)

println('get_Exist_Address: ' + get_Exist_Address)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Profile Setting E2E', 3, 1, get_Exist_Address)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt Address'), 30)

String get_AddressTxt = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt Address'), 10)

CustomKeywords.'data.Validation.validate1'(get_AddressTxt, 'Address')

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Edit_Address'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Edit_Address'), 30)

Mobile.delay(2)

// Disclaimer validation
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt Disclaimer(Address)'), 30)

String get_DisclaimerAddress = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt Disclaimer(Address)'), 
    10)

CustomKeywords.'data.Validation.validate1'(get_DisclaimerAddress, 'Upload any one of the following: Ejari, latest utility bill, latest phone bill, latest Internet bill')

// File Format Validation
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt_Upload files Format (Address)'), 30)

String get_Files_Format = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt_Upload files Format (Address)'), 
    10)

CustomKeywords.'data.Validation.validate1'(get_Files_Format, 'Upload a file in PDF, JPEG, or PNG format')


// ── Push passport PNG file to device ─────────────────────────────────────
// Pushing to Chrome's sandbox — appears as On My iPhone → Chrome folder in Files picker
String projectDir = RunConfiguration.getProjectDir()
byte[] imageBytes  = new File("$projectDir/Assets/Address/Utility.png").bytes
iosDriver.pushFile('@com.google.chrome.ios/Documents/Utility.png', imageBytes )
KeywordUtil.logInfo("File pushed — size: ${imageBytes .length} bytes")
WebUI.delay(2)

// Tap Upload
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Upload proof of your address'), 30)

String get_Uploadproof_of_your_address = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Upload proof of your address'), 
    10)

CustomKeywords.'data.Validation.validate1'(get_Uploadproof_of_your_address, 'Upload proof of your address')

Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Upload proof of your address'), 30)


// ── Handle file picker (iOS) ──────────────────────────────────────────────
// handleIOSPicker: taps Browse → On My iPhone → Chrome folder → selects file
KeywordUtil.logInfo("Calling handleFilePicker for iOS")
CustomKeywords.'data.MobileFileHelper.handleFilePicker'('Utility.png', 'ios')
KeywordUtil.logInfo('File picker handled')


//// ── Check if Continue is now active ──────────────────────────────────────
//boolean continueActive = false
//try {
//	Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/profile_Passport/btn_Continue'), 5)
//	continueActive = true
//	KeywordUtil.logInfo('Continue button is active — upload successful')
//} catch (Exception e) {
//	KeywordUtil.logInfo('Continue not active — app may have opened image in viewer')
//}
//
//// ── If image opened in viewer, navigate back using iOS driver ─────────────
//if (!continueActive) {
//	try {
//		iosDriver.navigate().back()
//		WebUI.delay(2)
//		KeywordUtil.logInfo('Navigated back from viewer on iOS')
//	} catch (Exception e) {
//		KeywordUtil.logInfo("Back navigation failed: ${e.message}")
//	}
//}




