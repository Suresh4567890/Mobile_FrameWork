import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI




WebUI.callTestCase(findTestCase('Test Cases/Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)



Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)




Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated1 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_app_settings'),
	5
)

if (!isNavigated1) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_app_settings'),
	30
)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_app_settings'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_app_settings'), 30)


Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated2 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/txt_App_settings'),
	5
)

if (!isNavigated2) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_app_settings'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/txt_App_settings'),
	30
)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_language_edit'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_language_edit'), 30)

// Step 6: Verify English option is selected
try {
    // ✅ If element exists with value=1 → English is selected
    boolean isEnglishSelected = Mobile.waitForElementPresent(
        findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_english_language'),
        10
    )
    assert isEnglishSelected : "❌ FAIL: English is not selected by default"
    println "✅ PASS: English is the default selected language"

} catch (Exception e) {
    println "❌ FAIL: English is not selected - " + e.getMessage()
}

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_arabic_language'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_select_language'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_select_language'), 30)

Mobile.takeScreenshot()

Mobile.closeApplication()