import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
//new ones
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
//latest
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent

not_run: WebUI.callTestCase(findTestCase('Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

AndroidDriver driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnkSecurity'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnkSecurity'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 30)

Mobile.scrollToText('Must be different from your previous passcode', FailureHandling.OPTIONAL)

String password = GlobalVariable.password

String correct_Pswd = GlobalVariable.password

String fiveDigit_Pswd = '15732'

String sequential_pswd = '123456'

String repeating_num_pswd = '111111'

String dob = '040695'

String phone = '565577'

String prev_passcode = '332211'

String new_password = '143731'

String mismatch_newpassword = '143732'

////CURRENT PASSCODE
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 30)
//
//Mobile.delay(3)
//
//for (int i = 0; i < correct_Pswd.length(); i++) {
//	driver.executeScript('mobile: type', [('text') : String.valueOf(correct_Pswd.charAt(i))])
//	Thread.sleep(500)
//}
//
//try {
//	Mobile.hideKeyboard()
//} catch (Exception e) {
//	e.printStackTrace()
//}
//
////NEW PASSCODE   sequential
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 30)
//Mobile.delay(1)
//
//for (int i = 0; i < sequential_pswd.length(); i++) {
//	driver.executeScript('mobile: type', [('text') : String.valueOf(sequential_pswd.charAt(i))])
//	Thread.sleep(500)
//}
//
//try {
//	Mobile.hideKeyboard()
//} catch (Exception e) {
//	e.printStackTrace()
//}
////
////String txt_rep_pswd_val = Mobile.getText(
////	findTestObject('null'), 5)
////println(txt_rep_pswd_val)
////Mobile.verifyEqual(txt_rep_pswd_val, "Sequential or repeated digits are not permitted")
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/security_setting_validation/txt_newPassCode'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/security_setting_validation/txt_newPassCode'), 30)
//****************
// SEQUENTIAL DIGITS VALIDATION
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 
    30)

Mobile.delay(2)

for (int i = 0; i < correct_Pswd.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(correct_Pswd.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 
    30)

println('Sequential validation check ' + sequential_pswd)

Mobile.delay(2)

for (int i = 0; i < sequential_pswd.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(sequential_pswd.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

String validationSequential = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/security_setting_validation/txt_sequentialorRepeatedValidation'), 
    5)

println(validationSequential)

Mobile.verifyEqual(validationSequential, 'Sequential or repeated digits are not permitted')

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_back_changePasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_back_changePasscode'), 
    30)

////  REPEATING DIGITS VALIDATION
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 
    30)

Mobile.delay(2)

for (int i = 0; i < correct_Pswd.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(correct_Pswd.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 
    30)

println('Repeating Number validation check ' + repeating_num_pswd)

Mobile.delay(2)

for (int i = 0; i < repeating_num_pswd.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(repeating_num_pswd.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

String validationRepeating = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/security_setting_validation/txt_sequentialorRepeatedValidation'), 
    5)

println(validationRepeating)

Mobile.verifyEqual(validationRepeating, 'Sequential or repeated digits are not permitted')

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_back_changePasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_back_changePasscode'), 
    30)

// MISMATCH BETWEEN NEW PASSCODE AND CONFIRM PASSCODE
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 
    30)

println('Mismatch check')

println('new password ' + new_password)

println('confirm password ' + mismatch_newpassword)

Mobile.delay(2)

for (int i = 0; i < correct_Pswd.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(correct_Pswd.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 
    30)

Mobile.delay(2)

for (int i = 0; i < new_password.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(new_password.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/confirmPasscodeFirstotp'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/confirmPasscodeFirstotp'), 
    30)

Mobile.delay(2)

for (int i = 0; i < mismatch_newpassword.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(mismatch_newpassword.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

String validationPasscodeMismatch = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/security_setting_validation/txt_passcodeMismatchValidation'), 
    5)

println(validationPasscodeMismatch)

Mobile.verifyEqual(validationPasscodeMismatch, 'The passcodes do not match.')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_back_changePasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_back_changePasscode'), 
    30)

// NO PREVIOUS PASSCODE
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 
    30)

Mobile.delay(2)

for (int i = 0; i < correct_Pswd.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(correct_Pswd.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 
    30)

println('No previous passcode check')

println('current passcode ' + correct_Pswd)

println('new passcode ' + correct_Pswd)

Mobile.delay(2)

for (int i = 0; i < correct_Pswd.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(correct_Pswd.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

String validationExistingPasscode = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/security_setting_validation/txt_validationNoPreviousPasscode'), 
    5)

println(validationExistingPasscode)

Mobile.verifyEqual(validationExistingPasscode, 'Passcode must be different from the last one.')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_back_changePasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_back_changePasscode'), 
    30)

