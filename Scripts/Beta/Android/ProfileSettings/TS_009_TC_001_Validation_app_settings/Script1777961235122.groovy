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

Mobile.delay(3)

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

// ✅ Verify back button (<) on top left is present
boolean isBackPresent = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_backbutton_appsettings'), 
    10)

assert isBackPresent : '❌ FAIL: Back button is not present'

println(' Back button is present')

// ✅ Verify Language option is present
// xpath: //android.view.ViewGroup[@content-desc="Language, English"]
boolean isLanguagePresent = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/verify_lanuage_appsetting'), 
    10)

assert isLanguagePresent : '❌ FAIL: Language option not found'

println(' Language option is present and correct')

//dataprivacy
boolean isDataPrivacyPresent = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/verify_dataprivacy_appsetting'), 
    10)

assert isDataPrivacyPresent : '❌ FAIL: Data Privacy option is not present'

println(' Data Privacy option is present')

// ✅ Verify Terms and Conditions option
boolean isTermsPresent = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/verify_terms_appsettings'), 
    10)

assert isTermsPresent : '❌ FAIL: Terms and Conditions option is not present'

println(' Terms and Conditions option is present')

println(' All App Settings elements verified successfully')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_backbutton_appsettings'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_backbutton_appsettings'), 30)

// ✅ Verify App Settings header text is present
boolean isHeaderPresent = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/txt_profile_settings'), 
    10)

assert isHeaderPresent : '❌ FAIL: App Settings header is not present'

println('Profile Settings header is present')

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_app_settings'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_backbutton_appsettings'), 
    30)

//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_terms_and_condition'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_language'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/txt_Change_Language'), 
    30)

String changeLanguageText = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/txt_Change_Language'), 
    5)

println("Actual text: '$changeLanguageText'")

assert changeLanguageText == 'Change Language'

println(' Change Language header text is correct')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_close_changelanguage'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/btn_close_changelanguage'), 30)

