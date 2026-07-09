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


import utility.WriteExcel_ClmnName
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration


WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIN_resetPassword'), [:], FailureHandling.STOP_ON_FAILURE)

IOSDriver driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/lnk_security'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/lnk_security'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_changePasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_changePasscode'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_changePasscode'), 30)
String headingChangePasscode = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_changePasscode'), 20)
println(headingChangePasscode)
Mobile.verifyEqual(headingChangePasscode, "Change passcode")

//Mobile.scrollToText('Must be different from your previous passcode', FailureHandling.OPTIONAL)
//driver.executeScript("mobile: scroll", [
//	direction: "down"
//])




Mobile.verifyElementExist(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 
    20)

Mobile.verifyElementExist(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 
    20)

Mobile.verifyElementExist(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/confPasscode_FirstOtp'), 
    20)

Mobile.verifyElementExist(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeIcon_currentPasscode'), 
    20)

Mobile.verifyElementExist(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeicon_NewPasscode'), 
    20)

Mobile.verifyElementExist(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeicon_ConfirmPasscode'), 
    20)



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_ruleSixDigit'), 30)
String rule_minsix_ios = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_ruleSixDigit'), 
    20)

println(rule_minsix_ios)

Mobile.verifyEqual(rule_minsix_ios, 'Must be at least 6 digit long')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_rule_NoRepeating'), 30)
String rule_noRepeating_ios = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_rule_NoRepeating'), 
    20)

println(rule_noRepeating_ios)

Mobile.verifyEqual(rule_noRepeating_ios, 'Cannot contain repeating numbers like 111111')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_rule_NoSequential'), 30)
String rule_noSequential_ios = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_rule_NoSequential'), 
    20)

println(rule_noSequential_ios)

Mobile.verifyEqual(rule_noSequential_ios, 'Cannot be sequential numbers like 123456 or 654321')


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_ruleNoDOB'), 30)
String rule_noDOB_ios = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_ruleNoDOB'), 
    20)

println(rule_noDOB_ios)

Mobile.verifyEqual(rule_noDOB_ios, 'Cannot match your date of birth or phone number')


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_rule_NoPrevPassCode'), 30)
String rule_noPrevPasscode_ios = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_rule_NoPrevPassCode'), 
    20)

println(rule_noPrevPasscode_ios)

Mobile.verifyEqual(rule_noPrevPasscode_ios, 'Must be different from your previous passcode')






String inc_Pswd = '123456'

String correct_Pswd = findTestData('Profile Setting E2E').getValue('Current_Password',11)

// Increment current password by 1
int updatedPassword1 = Integer.parseInt(correct_Pswd) + 1

// Convert back to String
String updatedPasswordStr1 = String.valueOf(updatedPassword1)

println("Updated Password : " + updatedPasswordStr1)






String newPswd = updatedPasswordStr1

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 
    30)

Mobile.delay(3)

//for (int i = 0; i < inc_Pswd.length(); i++) {
//	driver.executeScript('mobile: type', [('text') : String.valueOf(inc_Pswd.charAt(i))])
//	Thread.sleep(500)
//}
//
//try {
//	Mobile.hideKeyboard()
//} catch (Exception e) {
//	e.printStackTrace()
//}
// ✅ Type username using sendKeys
for (char c : inc_Pswd.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_IncorrectPswd_val'), 30)
String incorrectpswdValidaiton = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_IncorrectPswd_val'), 
    20)

println(incorrectpswdValidaiton)

Mobile.verifyEqual(incorrectpswdValidaiton, 'Incorrect passcode')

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
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_backChangePasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_backChangePasscode'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_changePasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_changePasscode'), 30)



// Entering all 3 passcodes



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 
    30)

Mobile.delay(1)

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
for (char c : correct_Pswd.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 30)

Mobile.delay(1)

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
for (char c : newPswd.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/confPasscode_FirstOtp'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/confPasscode_FirstOtp'), 30)

Mobile.delay(1)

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
for (char c : newPswd.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}



// ENTERED ALL 3 PASSCODES





//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_continue_changePasscode'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_continue_changePasscode'), 30)
//current passcode

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 30)
String mask_item = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 
    20)
//
println(mask_item)
//
//Mobile.verifyEqual(mask_item, '•')
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeIcon_currentPasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeIcon_currentPasscode'), 
    30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 30)
String unMask_item = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 
    20)

println(unMask_item)
//
////assert unMask_item.matches('[0-9]')
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeIcon_currentPasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeIcon_currentPasscode'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 30)
String mask_itemre = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 
    20)

println(mask_itemre)
//
//Mobile.verifyEqual(mask_itemre, '•')





//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 30)
//new  passcode
String mask_itemnew = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 
    20)

println(mask_itemnew)

//Mobile.verifyEqual(mask_itemnew, '•')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeicon_NewPasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeicon_NewPasscode'), 30)

//String unMask_itemnew = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 
//    5)
//
//println(unMask_itemnew)

//assert unMask_itemnew.matches('[0-9]')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeicon_NewPasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeicon_NewPasscode'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 30)
String mask_itemnewre = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/newPasscode_FirstOtp'), 
    5)

println(mask_itemnewre)

//Mobile.verifyEqual(mask_itemnewre, '•')



//confirm passcode
//String mask_itemconf = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/confPasscode_FirstOtp'), 
//    5)
//
//println(mask_itemconf)

//Mobile.verifyEqual(mask_itemconf, '•')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeicon_ConfirmPasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeicon_ConfirmPasscode'), 
    30)

//String unMask_itemconf = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/confPasscode_FirstOtp'), 
//    5)
//
//println(unMask_itemconf)

//assert unMask_itemconf.matches('[0-9]')
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeicon_ConfirmPasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/eyeicon_ConfirmPasscode'), 
    30)

//String mask_itemconfre = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/currentPasscode_FirstOtp'), 
//    5)
////
//println(mask_itemconfre)
//
////Mobile.verifyEqual(mask_itemconfre, '•')






Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_continue_change passcode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/btn_continue_change passcode'), 
    30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_passcodeUpdated'), 30)
String confirmPasscodeUpdated = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/txt_passcodeUpdated'), 
    20)

println(confirmPasscodeUpdated)

Mobile.verifyEqual(confirmPasscodeUpdated, 'Passcode updated')

Mobile.takeScreenshot()


String filePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'


//newPswd
CustomKeywords.'utility.WriteExcel_ClmnName.setCellValue'(filePath, 'Profile Setting E2E', 'Current_Password', 12, newPswd.toString())










Mobile.closeApplication()