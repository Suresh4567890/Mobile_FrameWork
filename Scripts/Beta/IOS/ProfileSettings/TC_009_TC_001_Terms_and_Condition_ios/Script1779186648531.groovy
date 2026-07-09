import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import io.appium.java_client.ios.IOSDriver as IOSDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory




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


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/txt_App_settings'), 30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/txt_App_settings'), 'App settings')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/txt_Terms and Condition'), 'Terms and conditions')

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_terms_and_condition'), 30)

Mobile.delay(2)


IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)
TestObject privacyNoticeObj = new TestObject()

privacyNoticeObj.addProperty(
	'xpath',
	ConditionType.EQUALS,
	"//*[contains(@name,'PRIVACY NOTICE')]"
)

// Get full page text
String privacyText = Mobile.getText(privacyNoticeObj, 10)

println("Page Text: " + privacyText)

// Validate text contains PRIVACY NOTICE
assert privacyText.contains('PRIVACY NOTICE') :
	"❌ FAIL: PRIVACY NOTICE text not found"

println("✅ PASS: PRIVACY NOTICE text verified")

driver.activateApp("com.EIBANK.com")

Mobile.delay(2)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/txt_App_settings'), 'App settings')

Mobile.closeApplication()
