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


//new ones
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import io.appium.java_client.android.AndroidDriver

//latest
import io.appium.java_client.android.AndroidDriver
import io.appium.java_client.android.nativekey.AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent




import utility.WriteExcel_ClmnName
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration

//WebUI.callTestCase(findTestCase('Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)
WebUI.callTestCase(findTestCase('Beta/Android/SignIn/singIn_Common_for_resetPassword'), [:], FailureHandling.STOP_ON_FAILURE)
//Test Cases/Beta/Android/SignIn/singIn_Common_for_resetPassword

AndroidDriver driver = MobileDriverFactory.getDriver()


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_icon_resetPassword'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_icon_resetPassword'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnkSecurity'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnkSecurity'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 30)
Mobile.scrollToText('Must be different from your previous passcode', FailureHandling.OPTIONAL)

//String headingChangePasscode = Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txt_heading_changePasscode'), 5)
//println(headingChangePasscode)
//Mobile.verifyEqual(headingChangePasscode, "Change passcode")

Mobile.verifyElementExist(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 10)
Mobile.verifyElementExist(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 10)
Mobile.verifyElementExist(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/confirmPasscodeFirstotp'), 10)

Mobile.verifyElementExist(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_currentPasscode'), 10)
Mobile.verifyElementExist(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_newPasscode'), 10)
Mobile.verifyElementExist(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_confirmPasscode'), 10)

String rule_minsix = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txt_rule_6digit'), 5)
println(rule_minsix)
Mobile.verifyEqual(rule_minsix, "Must be at least 6 digit long")

String rule_noRepeating = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txt_rule_noRepetingNumbers'), 5)
println(rule_noRepeating)
Mobile.verifyEqual(rule_noRepeating, "Cannot contain repeating numbers like 111111")

String rule_noSequential = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txt_rule_NoSequentialNumbers'), 5)
println(rule_noSequential)
Mobile.verifyEqual(rule_noSequential, "Cannot be sequential numbers like 123456 or 654321")

String rule_noDOB = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txt_rule_dob'), 5)
println(rule_noDOB)
Mobile.verifyEqual(rule_noDOB, "Cannot match your date of birth or phone number")

String rule_noPrevPasscode = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txt_rule_noPreviousPasscode'), 5)
println(rule_noPrevPasscode)
Mobile.verifyEqual(rule_noPrevPasscode, "Must be different from your previous passcode")

String inc_Pswd="123456"

//String correct_Pswd="112233"

String correct_Pswd=findTestData('Profile Setting E2E').getValue('Current_Password',11)
//String newPswd="100003"

// Increment current password by 1
int updatedPassword1 = Integer.parseInt(correct_Pswd) + 1

// Convert back to String
String updatedPasswordStr1 = String.valueOf(updatedPassword1)

println("Updated Password : " + updatedPasswordStr1)








String newPswd=updatedPasswordStr1


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 30)

Mobile.delay(3)

for (int i = 0; i < inc_Pswd.length(); i++) {
	driver.executeScript('mobile: type', [('text') : String.valueOf(inc_Pswd.charAt(i))])
	Thread.sleep(500)
}

try {
	Mobile.hideKeyboard()
} catch (Exception e) {
	e.printStackTrace()
}

String incorrectpswdValidaiton = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txt_incorrect_passcode'), 5)
println(incorrectpswdValidaiton)
Mobile.verifyEqual(incorrectpswdValidaiton, "Incorrect passcode")

//TestObject continueBtn = findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_continue_changePasscode')
//
//// Verify button is disabled
//Mobile.verifyElementAttributeValue(
//	continueBtn,
//	'enabled',
//	'false',
//	5
//)


//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 30)
//
//Mobile.delay(3)
//// Press backspace 6 times to clear existing passcode
//for (int i = 0; i < 6; i++) {
//	driver.executeScript('mobile: pressKey', [('keycode'): 67])  // 67 = KEYCODE_DEL (Backspace)
//	Thread.sleep(300)
//}


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_back_changePasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_back_changePasscode'), 30)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 30)



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 30)
Mobile.delay(1)

for (int i = 0; i < correct_Pswd.length(); i++) {
	driver.executeScript('mobile: type', [('text') : String.valueOf(correct_Pswd.charAt(i))])
	Thread.sleep(500)
}

try {
	Mobile.hideKeyboard()
} catch (Exception e) {
	e.printStackTrace()
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 30)
Mobile.delay(1)

for (int i = 0; i < newPswd.length(); i++) {
	driver.executeScript('mobile: type', [('text') : String.valueOf(newPswd.charAt(i))])
	Thread.sleep(500)
}

try {
	Mobile.hideKeyboard()
} catch (Exception e) {
	e.printStackTrace()
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/confirmPasscodeFirstotp'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/confirmPasscodeFirstotp'), 30)
Mobile.delay(1)

for (int i = 0; i < newPswd.length(); i++) {
	driver.executeScript('mobile: type', [('text') : String.valueOf(newPswd.charAt(i))])
	Thread.sleep(500)
}

try {
	Mobile.hideKeyboard()
} catch (Exception e) {
	e.printStackTrace()
}

//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_continue_changePasscode'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_continue_changePasscode'), 30)


//current passcode
String mask_item = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 5)
println(mask_item)
Mobile.verifyEqual(mask_item, "•")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_currentPasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_currentPasscode'), 30)

String unMask_item = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 5)
println(unMask_item)
assert unMask_item.matches("[0-9]") : "Expected a digit or masked character, got: " + unMask_item


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_currentPasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_currentPasscode'), 30)
String mask_itemre = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/currentPasscodeFirstotp'), 5)
println(mask_itemre)
Mobile.verifyEqual(mask_itemre, "•")

//new  passcode
String mask_itemnew = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 5)
println(mask_itemnew)
Mobile.verifyEqual(mask_itemnew, "•")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_newPasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_newPasscode'), 30)

String unMask_itemnew = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 5)
println(unMask_itemnew)
assert unMask_itemnew.matches("[0-9]") : "Expected a digit or masked character, got: " + unMask_itemnew


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_newPasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_newPasscode'), 30)
String mask_itemnewre = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/newPasscodeFirstotp'), 5)
println(mask_itemnewre)
Mobile.verifyEqual(mask_itemnewre, "•")

//confirm passcode
String mask_itemconf = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/confirmPasscodeFirstotp'), 5)
println(mask_itemconf)
Mobile.verifyEqual(mask_itemconf, "•")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_confirmPasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_confirmPasscode'), 30)

String unMask_itemconf = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/confirmPasscodeFirstotp'), 5)
println(unMask_itemconf)
assert unMask_itemconf.matches("[0-9]") : "Expected a digit or masked character, got: " + unMask_itemconf


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_confirmPasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/eyeicon_confirmPasscode'), 30)

String mask_itemconfre = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/confirmPasscodeFirstotp'), 5)
println(mask_itemconfre)
Mobile.verifyEqual(mask_itemconfre, "•")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_continue_changePasscode'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_continue_changePasscode'), 30)

String confirmPasscodeUpdated = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txt_passcodeUpdated'), 5)
println(confirmPasscodeUpdated)
Mobile.verifyEqual(confirmPasscodeUpdated, "Passcode updated")

Mobile.takeScreenshot()

String filePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'


//newPswd
CustomKeywords.'utility.WriteExcel_ClmnName.setCellValue'(filePath, 'Profile Setting E2E', 'Current_Password', 12, newPswd.toString())










// Performing the login after
//Mobile.delay(2)
//
////Mobile.scrollToText('Login', FailureHandling.OPTIONAL)
//
////Mobile.swipe(500, 700, 500, 300, 1000)
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btnLoginPasscodeUpdated'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btnLoginPasscodeUpdated'), 30)
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txtbx_updatedPasscode'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txtbx_updatedPasscode'), 30)
//
//
//
//for (int i = 0; i < newPswd.length(); i++) {
//	driver.executeScript('mobile: type', [('text') : String.valueOf(newPswd.charAt(i))])
//	Thread.sleep(500)
//}
//
//try {
//	Mobile.hideKeyboard()
//} catch (Exception e) {
//	e.printStackTrace()
//}
//
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btnLogin'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btnLogin'), 30)
//
//
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txt_search'), 30)
//
//Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txt_search'), 'Search')
//Mobile.takeScreenshot()


//Mobile.closeApplication()