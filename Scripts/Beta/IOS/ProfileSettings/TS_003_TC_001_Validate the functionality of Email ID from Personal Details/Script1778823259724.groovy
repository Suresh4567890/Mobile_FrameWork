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
import io.appium.java_client.ios.IOSDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import org.openqa.selenium.By
import io.appium.java_client.ios.IOSDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import org.openqa.selenium.Keys
import io.appium.java_client.ios.IOSDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling

// Excel File Path
String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

def ExcelEmail = findTestData('Profile Setting E2E').getValue('Email', 1)

WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)

// ios
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_PersonalDetails'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_PersonalDetails'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt_Existing_Email_ID'), 30)

String get_txt_Existing_Email_ID = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt_Existing_Email_ID'), 
    10)

println('get_txt_Existing_Email_ID: ' + get_txt_Existing_Email_ID)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Profile Setting E2E', 1, 1, get_txt_Existing_Email_ID)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Edit_EmailID'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Edit_EmailID'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_Email_ID_text (P)'), 30)

String popupEmailText = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_Email_ID_text (P)'), 10)

println('Email para text: ' + popupEmailText)

Mobile.verifyElementVisible(findTestObject('Beta/IOS/Pages/Customer Profile/get_Email_ID_text (P)'), 10)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/input_txt Email_ID'), 30)

TestObject inputEmail = findTestObject('Beta/IOS/Pages/Customer Profile/input_txt Email_ID')

def randomNum = new Random().nextInt(100)

def editedName = ExcelEmail + randomNum

println('editedNameOnly ' + editedName)

Mobile.tap(inputEmail, 10)

// Get driver
//IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)
def driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/input_txt Email_ID'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/input_txt Email_ID'), 10)

Mobile.delay(2)

// Type character by character using keyboard
// ✅ Type username using sendKeys
for (char c : get_txt_Existing_Email_ID.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_Error Msg (Existing Email)'), 30)

String ErrorMs01 = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_Error Msg (Existing Email)'), 10)

if (ErrorMs01.contains('Email cannot be the same as before')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + ErrorMs01)
}


// STEP 1: Tap field to focus
Mobile.tap(inputEmail, 10)
Mobile.delay(1)

// STEP 2: Clear field (MOST STABLE FOR IOS)
Mobile.clearText(inputEmail, 10)

// ✅ Type username using sendKeys
for (char c1 : editedName.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c1))
	Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_Error Msg (Existing Email)'), 30)

String ErrorMs02 = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_Error Msg (Existing Email)'), 10)

if (ErrorMs02.contains('Invalid email ID')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + ErrorMs02)
}


// STEP 1: Tap field to focus
Mobile.tap(inputEmail, 10)
Mobile.delay(1)

// STEP 2: Clear field (MOST STABLE FOR IOS)
Mobile.clearText(inputEmail, 10)

def editedEmail = (ExcelEmail + randomNum) + '@gmail.com'

println('editedEmail: ' + editedEmail)

// Type email character by character (BrowserStack compatible)
// ✅ Type username using sendKeys
for (char c2 : editedEmail.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c2))
	Thread.sleep(200)
}

// Extra wait after typing to ensure all characters are entered
Mobile.delay(2)

// ✅ Robust keyboard dismissal after username - Method 1: hideKeyboard()
try {
    Mobile.hideKeyboard()

    Mobile.delay(2)

    println('Username keyboard - Method 1 success: hideKeyboard()')
}
catch (Exception e) {
    println('Username keyboard - Method 1 failed: ' + e.getMessage())
} 

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/btn_SaveChanges(Email)'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/btn_SaveChanges(Email)'), 30)

Mobile.delay(2)

//// Enter OTP
////String password = GlobalVariable.password
//def Email_OTP = findTestData('Profile Setting E2E').getValue('Email_OTP', 1)
//
//// Enter Password
//String password = GlobalVariable.password
//
//// Get driver
//// AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)
//Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Email(OTP)'), 30)
//
//Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Email(OTP)'), 10)
//
//Mobile.delay(2)
//
//// Type password character by character (BrowserStack compatible)
//// ✅ Type username using sendKeys
//for (char OTP : Email_OTP.toCharArray()) {
//	driver.switchTo().activeElement().sendKeys(String.valueOf(OTP))
//	Thread.sleep(200)
//}
//
//Mobile.delay(1)
//
//// ✅ Robust keyboard dismissal after password - Method 1: hideKeyboard()
//try {
//    Mobile.hideKeyboard()
//
//    Mobile.delay(1)
//
//    println('Keyboard hidden via hideKeyboard()')
//}
//catch (Exception e) {
//    println('hideKeyboard() failed: ' + e.getMessage())
//} 
//
//// ✅ Robust keyboard dismissal for iOS
//
//try {
//    Mobile.hideKeyboard(FailureHandling.OPTIONAL)
//    Mobile.delay(1)
//    println('Keyboard dismissed in iOS')
//}
//catch (Exception e) {
//    println('iOS keyboard dismissal failed: ' + e.getMessage())
//}
//
//
//// ✅ Robust keyboard dismissal after password - Method 3: Tap blank area using Actions
//try {
//    new Actions(driver).moveToLocation(200, 200).click().perform()
//
//    Mobile.delay(1)
//
//    println('Tapped outside to dismiss keyboard')
//}
//catch (Exception e) {
//    println('Tap outside fallback failed: ' + e.getMessage())
//} 
//
//// Extra buffer for BrowserStack emulator keyboard animation
////Mobile.delay(4)
//Mobile.delay(1)
//
//Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Password(Email)'), 30)
//
//Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Password(Email)'), 10)
//
////Mobile.delay(2)
//// Type password character by character (BrowserStack compatible)
//
//for (char pass : password.toCharArray()) {
//	driver.switchTo().activeElement().sendKeys(String.valueOf(pass))
//	Thread.sleep(200)
//}
//Mobile.delay(1)
//
//// ✅ Robust keyboard dismissal after password - Method 1: hideKeyboard()
//try {
//    Mobile.hideKeyboard()
//
//    Mobile.delay(1)
//
//    println('Keyboard hidden via hideKeyboard()')
//}
//catch (Exception e) {
//    println('hideKeyboard() failed: ' + e.getMessage())
//} 
//
//// ✅ Robust keyboard dismissal after password - Method 2: BACK key press
//try {
//    Mobile.tap(findTestObject('YourObjectRepository/btn_Done'), 10)
//
//    Mobile.delay(1)
//
//    println('Keyboard dismissed via Done button')
//}
//catch (Exception e) {
//    println('Done button fallback failed: ' + e.getMessage())
//}
//
//// ✅ Robust keyboard dismissal after password - Method 3: Tap blank area using Actions
//try {
//    new Actions(driver).moveToLocation(200, 200).click().perform()
//
//    Mobile.delay(1)
//
//    println('Tapped outside to dismiss keyboard')
//}
//catch (Exception e) {
//    println('Tap outside fallback failed: ' + e.getMessage())
//} 
//
//// Extra buffer for BrowserStack emulator keyboard animation
//Mobile.delay(4)
//
//// Email ID Validation
//Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt Updated_Email_ID'), 30)
//
//String Updated_Email_ID = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt Updated_Email_ID'), 10)
//
//println('Updated_Email_ID: ' + Updated_Email_ID)
//
//if (Updated_Email_ID.contains(editedEmail)) {
//    KeywordUtil.markPassed('Validation Passed')
//} else {
//    KeywordUtil.markFailed('Validation Failed. Expected: ' + Updated_Email_ID)
//}
//
//CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Profile Setting E2E', 1, 4, Updated_Email_ID)
//
