import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.interactions.Actions as Actions
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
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

// Excel File Path
String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

def Excel_phNumber = findTestData('Profile Setting E2E').getValue('phNumber', 2)

not_run: WebUI.callTestCase(findTestCase('Beta/Android/ProfileSettings/Login_J/Login_android_J'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Customer Profile/tap_PersonalDetails'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Customer Profile/tap_PersonalDetails'), 30)

//
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Customer Profile/get_txt_Existing_phNumber'), 30)

String get_txt_Existing_phNumber = Mobile.getText(findTestObject('Beta/Android/Pages/Customer Profile/get_txt_Existing_phNumber'), 
    10)

println('get_txt_Existing_phNumber: ' + get_txt_Existing_phNumber)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Profile Setting E2E', 1, 5, get_txt_Existing_phNumber)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Customer Profile/tap_Edit_phNumber'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Customer Profile/tap_Edit_phNumber'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Customer Profile/get_txt Disclaimer(phone)'), 30)

String get_DisclaimerPH = Mobile.getText(findTestObject('Beta/Android/Pages/Customer Profile/get_txt Disclaimer(phone)'), 
    10)

println('get_DisclaimerPH: ' + get_DisclaimerPH)

Mobile.verifyElementVisible(findTestObject('Beta/Android/Pages/Customer Profile/get_txt Disclaimer(phone)'), 10)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Customer Profile/input_txt phNumber'), 30)

TestObject inputPhone = findTestObject('Beta/Android/Pages/Customer Profile/input_txt phNumber')

def randomNum = new Random().nextInt(100000)

def editedphNumber = '9123' + randomNum

println('editedphNumber ' + editedphNumber)

Mobile.tap(inputPhone, 10)

// Enter new text
// Get driver
AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Customer Profile/input_txt phNumber'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Customer Profile/input_txt phNumber'), 10)

Mobile.delay(2)

// Type email character by character (BrowserStack compatible)
for (int i = 0; i < get_txt_Existing_phNumber.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(get_txt_Existing_phNumber.charAt(i))])

    Thread.sleep(300)
}

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Customer Profile/get_Error Msg (Phone)'), 30)

String ErrorMs01 = Mobile.getText(findTestObject('Beta/Android/Pages/Customer Profile/get_Error Msg (Phone)'), 10)

if (ErrorMs01.contains('Phone number cannot be the same as before')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + ErrorMs01)
}

// Get existing text length
String existingText = Mobile.getAttribute(inputPhone, 'text', 10)

// clear text
for (int i = 0; i < existingText.length(); i++) {
    Mobile.sendKeys(inputPhone, Keys.chord(Keys.BACK_SPACE))
}

// Type email character by character (BrowserStack compatible)
for (int i = 0; i < editedphNumber.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(editedphNumber.charAt(i))])

    Thread.sleep(300)
}

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Customer Profile/get_Error Msg (Phone)'), 30)

String ErrorMs02 = Mobile.getText(findTestObject('Beta/Android/Pages/Customer Profile/get_Error Msg (Phone)'), 10)

if (ErrorMs02.contains('Mobile number must start with 50, 52, 54, 55, 56, or 58')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + ErrorMs02)
}

// clear text
for (int i = 0; i < existingText.length(); i++) {
    Mobile.sendKeys(inputPhone, Keys.chord(Keys.BACK_SPACE))
}

def phoneNo = Excel_phNumber + randomNum

println('phoneNo: ' + phoneNo)

// Type email character by character (BrowserStack compatible)
for (int i = 0; i < phoneNo.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(phoneNo.charAt(i))])

    Thread.sleep(300)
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

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Customer Profile/btn_SaveChanges(Phone)'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Customer Profile/btn_SaveChanges(Phone)'), 30)

Mobile.delay(2)

