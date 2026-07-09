import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.interactions.Actions as Actions
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
//import io.appium.java_client.android.AndroidDriver as AndroidDriver
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import org.openqa.selenium.Keys as Keys
import io.appium.java_client.ios.IOSDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory

// Excel File Path
String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

def Excel_phNumber = findTestData('Profile Setting E2E').getValue('phNumber', 2)

WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)

// ios
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_PersonalDetails'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_PersonalDetails'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt_Existing_phNumber'), 30)

String get_txt_Existing_phNumber = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt_Existing_phNumber'), 
    10)

println('get_txt_Existing_phNumber: ' + get_txt_Existing_phNumber)

// Remove +971 and spaces
String oldPhNumber = get_txt_Existing_phNumber.replace('+971', '').replaceAll('\\s+', '')

println(oldPhNumber)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Profile Setting E2E', 1, 5, oldPhNumber)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Edit_phNumber'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Edit_phNumber'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt Disclaimer(phone)'), 30)

String get_DisclaimerPH = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt Disclaimer(phone)'), 10)

println('get_DisclaimerPH: ' + get_DisclaimerPH)

Mobile.verifyElementVisible(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt Disclaimer(phone)'), 10)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/input_txt phNumber'), 30)

TestObject inputPhone = findTestObject('Beta/IOS/Pages/Customer Profile/input_txt phNumber')

def randomNum = new Random().nextInt(100000)

def editedphNumber = '9123' + randomNum

println('editedphNumber ' + editedphNumber)

Mobile.tap(inputPhone, 10)

// Enter new text
// Get driver
//IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)
def driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/input_txt phNumber'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/input_txt phNumber'), 10)

Mobile.delay(2)

// Type email character by character (BrowserStack compatible)
for (char old : oldPhNumber.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(old))
	Thread.sleep(200)
}


Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_Error Msg (Phone)'), 30)

String ErrorMs01 = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_Error Msg (Phone)'), 10)

if (ErrorMs01.contains('Phone number cannot be the same as before')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + ErrorMs01)
}

// Get existing text length
//String existingText = Mobile.getAttribute(inputPhone, 'name', 10)

// STEP 1: Tap field to focus
Mobile.tap(inputPhone, 10)
Mobile.delay(1)

// STEP 2: Clear field (MOST STABLE FOR IOS)
Mobile.clearText(inputPhone, 10)

// Type email character by character (BrowserStack compatible)
for (char edited : editedphNumber.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(edited))
	Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_Error Msg (Phone)'), 30)

String ErrorMs02 = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_Error Msg (Phone)'), 10)

if (ErrorMs02.contains('Mobile number must start with 50, 52, 54, 55, 56, or 58')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + ErrorMs02)
}

// STEP 1: Tap field to focus
Mobile.tap(inputPhone, 10)
Mobile.delay(1)

// STEP 2: Clear field (MOST STABLE FOR IOS)
Mobile.clearText(inputPhone, 10)

def phoneNo = Excel_phNumber + randomNum

println('phoneNo: ' + phoneNo)

// Type email character by character (BrowserStack compatible)
for (char phone : phoneNo.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(phone))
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

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/btn_SaveChanges(Phone)'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/btn_SaveChanges(Phone)'), 30)

Mobile.delay(2)

//// Enter OTP
////String password = GlobalVariable.password
//def Email_OTP = findTestData('Profile Setting E2E').getValue('Email_OTP', 1)
//
//// Enter Password
//String password = GlobalVariable.password
//
//// OTP Element
//Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Phone(OTP)'), 30)
//
//Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Phone(OTP)'), 10)
//
//Mobile.delay(2)
//
//// Type password character by character (BrowserStack compatible)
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
//// ✅ Robust keyboard dismissal after password - Method 2: BACK key press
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
//Mobile.delay(3)
//
//Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Phone(OTP)'), 30)
//
//Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Phone(OTP)'), 10)
//
//// Password Element
////Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Password(PhoneNumber)'), 30)
////
////Mobile.tap(findTestObject('Beta/IOS/Pages/Customer Profile/tap_Password(PhoneNumber)'), 10)
//
//
////Mobile.delay(2)
//// Type password character by character (BrowserStack compatible)
//for (char pass : password.toCharArray()) {
//	driver.switchTo().activeElement().sendKeys(String.valueOf(pass))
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
//// Mobile number validation
//
//Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt Updated_phNumber'), 30)
//
//String Updated_phNumber = Mobile.getText(findTestObject('Beta/IOS/Pages/Customer Profile/get_txt Updated_phNumber'), 10)
//
//println('Updated_phNumber: ' + Updated_phNumber)
//
//if (Updated_phNumber.contains(phoneNo)) {
//    KeywordUtil.markPassed('Validation Passed')
//} else {
//    KeywordUtil.markFailed('Validation Failed. Expected: ' + Updated_phNumber)
//}
//
//// Remove +971 and spaces
//String mobileNumber = Updated_phNumber.replace('+971', '').replaceAll('\\s+', '')
//
//println(mobileNumber)
//
//CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Profile Setting E2E', 1, 7, mobileNumber)
//
