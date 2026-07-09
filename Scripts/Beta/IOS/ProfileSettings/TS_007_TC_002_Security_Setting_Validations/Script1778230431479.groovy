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
// new ones
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.ios.IOSDriver as IOSDriver

WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

IOSDriver driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/lnk_security'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/lnk_security'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_changePasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_changePasscode'), 30)
Mobile.scrollToText('Must be different from your previous passcode', FailureHandling.OPTIONAL)
String password = GlobalVariable.password

String correct_Pswd=GlobalVariable.password
String fiveDigit_Pswd="15732"
//String sequential_pswd="123456"
//String repeating_num_pswd="111111"
String dob="040695"
String phone="565577"
//String prev_passcode="332211"
//String new_password="143731"
//String mismatch_newpassword="143732"


def sequential_pswd=findTestData('Profile Setting E2E').getValue('Sequential_Password',12)
def repeating_num_pswd=findTestData('Profile Setting E2E').getValue('Repeating_Number_Password',12)
def prev_passcode=findTestData('Profile Setting E2E').getValue('Previous Passcode',12)

def new_password=findTestData('Profile Setting E2E').getValue('Mis New Passcode',12)
def mismatch_newpassword=findTestData('Profile Setting E2E').getValue('Mis Confirm Passcode',12)

// SEQUENTIAL DIGITS VALIDATION
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 30)
Mobile.delay(2)
for (char c : correct_Pswd.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 30)
println("Sequential validation check "+sequential_pswd)
Mobile.delay(2)
for (char c : sequential_pswd.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/security_setting_validation/txt_sequential_validation'), 30)
String validationSequential = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/security_setting_validation/txt_sequential_validation'),
	20)
println(validationSequential)
Mobile.verifyEqual(validationSequential, 'Sequential or repeated digits are not permitted')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_backChangePasscode'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_backChangePasscode'), 30)




//  REPEATING DIGITS VALIDATION
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_changePasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_changePasscode'), 30)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 30)
println("Repeating validation check "+repeating_num_pswd)
Mobile.delay(2)
for (char c : correct_Pswd.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 30)
Mobile.delay(2)
for (char c : repeating_num_pswd.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/security_setting_validation/txt_sequential_validation'), 30)
String validationRepeatingNum = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/security_setting_validation/txt_sequential_validation'),
	20)
println(validationRepeatingNum)
Mobile.verifyEqual(validationRepeatingNum, 'Sequential or repeated digits are not permitted')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_backChangePasscode'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_backChangePasscode'), 30)



// MISMATCH BETWEEN NEW PASSCODE AND CONFIRM PASSCODE

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_changePasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_changePasscode'), 30)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 30)
println("Mismatch check")
println("new password "+new_password)
println("confirm password "+mismatch_newpassword)

Mobile.delay(2)
for (char c : correct_Pswd.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 30)
Mobile.delay(2)
for (char c : new_password.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/confPasscode_FirstOtp'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/confPasscode_FirstOtp'), 30)
Mobile.delay(2)
for (char c : mismatch_newpassword.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/security_setting_validation/txt_noMatchPasscode'), 30)
String validationPasscodeMismatch = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/security_setting_validation/txt_noMatchPasscode'),
	20)
println(validationPasscodeMismatch)
Mobile.verifyEqual(validationPasscodeMismatch, 'The passcodes do not match.')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_backChangePasscode'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_backChangePasscode'), 30)




// NO PREVIOUS PASSCODE
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_changePasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_changePasscode'), 30)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 30)
Mobile.delay(2)
for (char c : correct_Pswd.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 30)
println("No previous passcode check")
println("current passcode "+correct_Pswd)
println("new passcode "+correct_Pswd)

Mobile.delay(2)
for (char c : correct_Pswd.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/security_setting_validation/txt_noPreviousPasscode'), 30)
String validationExistingPasscode = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/security_setting_validation/txt_noPreviousPasscode'),
	20)
println(validationExistingPasscode)
Mobile.verifyEqual(validationExistingPasscode, 'Passcode must be different from the last one.')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_backChangePasscode'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_backChangePasscode'), 30)






Mobile.closeApplication()
