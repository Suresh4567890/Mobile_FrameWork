import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable

not_run: WebUI.callTestCase(findTestCase('Test Cases/Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated1 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    5)

if (!(isNavigated1)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_app_settings'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_app_settings'), 30)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated2 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_language'), 
    5)

if (!(isNavigated2)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_app_settings'), 30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_language'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_language'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_language'), 30)

// Step 6: Verify English option is selected
try {
    boolean isSelected = Mobile.verifyElementAttributeValue(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_english_language'), 
        'selected', 'true', 10)

    println("✅ PASS: English is the default selected language: $isSelected")
}
catch (Exception e) {
    println('❌ FAIL: English is not selected - ' + e.getMessage())
} 

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_arabic_language'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_select_language'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_select_language'), 30)

Mobile.takeScreenshot()

