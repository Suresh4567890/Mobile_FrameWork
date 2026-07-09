import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import io.appium.java_client.ios.IOSDriver as IOSDriver
import internal.GlobalVariable
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject

WebUI.callTestCase(findTestCase('Test Cases/Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

String username = GlobalVariable.username
String password = GlobalVariable.password
IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)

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


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/bnt_preference'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/bnt_preference'), 30)


Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated2 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/txt_current_currency'),
	5
)

if (!isNavigated2) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/bnt_preference'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/txt_current_currency'),
	30
)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_communication_channel'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_communication_channel'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated3 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_marketing_communication'),
	5
)

if (!isNavigated3) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_communication_channel'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_marketing_communication'),
	30
)



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_marketing_communication'), 30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_marketing_communication'), 'Marketing communication')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_Mandatory_notifications'), 'Mandatory notifications will not be impacted by these preferences')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_sms'), 'SMS')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_call'), 'Call')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_email'), 'Email')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_whatsapp'), 'WhatsApp')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_push_notifications'), 'Push notification')

Mobile.delay(2)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/btn_toggle_sms'), 30)

Mobile.delay(2)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/btn_continue'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_enterpassword_continue'), 30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_enterpassword_continue'), 'Enter your passcode to continue')

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/set_password_firstdigit'), 30)

Mobile.delay(3)

for (char c : password.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

// ✅ Dismiss keyboard using PointerInput
//hideIOSKeyboard(driver)
Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_communication_updated'), 30)
Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_communication_updated'), 'Marketing communication updated')

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/btn_gotoprofile'), 30)

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/bnt_preference'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/bnt_preference'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated4 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/txt_current_currency'),
	5
)

if (!isNavigated4) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/bnt_preference'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/txt_current_currency'),
	30
)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_communication_channel'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_communication_channel'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated5 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_marketing_communication'),
	5
)

if (!isNavigated5) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_communication_channel'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_marketing_communication'),
	30
)






Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_marketing_communication'), 30)

// ==========================================
// Toggle List
// ==========================================

// Toggle list
//def toggles = [
//	[name: 'SMS', locator: 'market_com_sms_common_toggle_pressable_001'],
//	[name: 'Call', locator: 'market_com_call_common_toggle_pressable_001'],
//	[name: 'Email', locator: 'market_com_email_common_toggle_pressable_001'],
//	[name: 'WhatsApp', locator: 'market_com_whatsapp_common_toggle_pressable_001'],
//	[name: 'Push notification', locator: 'market_com_push_common_toggle_pressable_001']
//]
//
//toggles.each { toggle ->
//
//	println "==================================="
//	println "Checking toggle: ${toggle.name}"
//
//	try {
//
//		TestObject toggleObj = new TestObject("toggle_${toggle.name}")
//
//		toggleObj.addProperty(
//			"xpath",
//			ConditionType.EQUALS,
//			"//XCUIElementTypeOther[@name='${toggle.locator}']"
//		)
//
//		boolean isPresent = Mobile.waitForElementPresent(
//			toggleObj,
//			5,
//			FailureHandling.OPTIONAL
//		)
//
//		if (!isPresent) {
//			println "⚠️ ${toggle.name} toggle not found"
//			return
//		}
//
//		// Get X coordinate of knob
//		String knobXpath =
//			"//XCUIElementTypeOther[@name='${toggle.locator}']" +
//			"/XCUIElementTypeOther/XCUIElementTypeOther"
//
//		TestObject knobObj = new TestObject("knob_${toggle.name}")
//
//		knobObj.addProperty(
//			"xpath",
//			ConditionType.EQUALS,
//			knobXpath
//		)
//
//		int xLocation = Mobile.getElementLeftPosition(
//			knobObj,
//			5
//		)
//
//		println "${toggle.name} knob X position = ${xLocation}"
//
//		/*
//		 OFF state → knob around x=306
//		 ON state  → knob around x=330
//
//		 
//		*/
//
//		if (xLocation > 320) {
//
//			println "✅ ${toggle.name} is ON → turning OFF"
//
//			Mobile.tap(toggleObj, 5)
//
//			Mobile.delay(1)
//
//		} else {
//
//			println "ℹ️ ${toggle.name} already OFF"
//		}
//
//	} catch (Exception e) {
//
//		println "⚠️ Error handling ${toggle.name}"
//		println e.getMessage()
//	}
//}
//
//println "==================================="
//println "✅ Toggle validation completed"


def toggles = [
	[
		name   : 'SMS',
		locator: 'market_com_sms_common_toggle_pressable_001',
		knob   : 'market_com_sms_common_toggle_animated_view_003'
	],
	[
		name   : 'Call',
		locator: 'market_com_call_common_toggle_pressable_001',
		knob   : 'market_com_call_common_toggle_animated_view_003'
	],
	[
		name   : 'Email',
		locator: 'market_com_email_common_toggle_pressable_001',
		knob   : 'market_com_email_common_toggle_animated_view_003'
	],
	[
		name   : 'WhatsApp',
		locator: 'market_com_whatsapp_common_toggle_pressable_001',
		knob   : 'market_com_whatsapp_common_toggle_animated_view_003'
	],
	[
		name   : 'Push notification',
		locator: 'market_com_push_common_toggle_pressable_001',
		knob   : 'market_com_push_common_toggle_animated_view_003'
	]
]

int enabledCount  = 0
int disabledCount = 0

toggles.each { toggle ->
	println "==================================="
	println "Checking toggle: ${toggle.name}"

	try {
		// ── Toggle container ──
		TestObject toggleObj = new TestObject("toggle_${toggle.name}")
		toggleObj.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//XCUIElementTypeOther[@name='${toggle.locator}']"
		)

		boolean isPresent = Mobile.waitForElementPresent(
			toggleObj, 5, FailureHandling.OPTIONAL
		)
		if (!isPresent) {
			println "⚠️ ${toggle.name} toggle not found — skipping"
			return
		}

		// ✅ Get toggle container dimensions
		int toggleLeft  = Mobile.getElementLeftPosition(toggleObj, 5)
		int toggleWidth = Mobile.getElementWidth(toggleObj, 5)
		int toggleMid   = toggleLeft + (toggleWidth / 2)
		println "${toggle.name} → toggleLeft=${toggleLeft} toggleWidth=${toggleWidth} toggleMid=${toggleMid}"

		// ── Knob object — using exact name from XML ──
		TestObject knobObj = new TestObject("knob_${toggle.name}")
		knobObj.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//XCUIElementTypeOther[@name='${toggle.knob}']"
		)

		boolean isKnobPresent = Mobile.waitForElementPresent(
			knobObj, 5, FailureHandling.OPTIONAL
		)
		if (!isKnobPresent) {
			println "⚠️ ${toggle.name} knob not found — skipping"
			return
		}

		// ✅ Get knob position
		int knobLeft  = Mobile.getElementLeftPosition(knobObj, 5)
		int knobWidth = Mobile.getElementWidth(knobObj, 5)
		int knobMid   = knobLeft + (knobWidth / 2)
		println "${toggle.name} → knobLeft=${knobLeft} knobMid=${knobMid} toggleMid=${toggleMid}"

		// ✅ Midpoint logic
		boolean isOn = knobMid > toggleMid
		println "${toggle.name} → isOn=${isOn}"

		if (isOn) {
			println "✅ ${toggle.name} is ON → turning OFF"
			Mobile.tap(toggleObj, 5)
			Mobile.delay(1)

			// ✅ Verify turned OFF
			int newKnobLeft = Mobile.getElementLeftPosition(knobObj, 5)
			int newKnobMid  = newKnobLeft + (knobWidth / 2)
			boolean isNowOff = newKnobMid < toggleMid

			if (isNowOff) {
				println "✅ ${toggle.name} successfully turned OFF"
			} else {
				println "⚠️ ${toggle.name} may not have turned OFF — retrying"
				Mobile.tap(toggleObj, 5)
				Mobile.delay(1)
			}
			enabledCount++

		} else {
			println "ℹ️ ${toggle.name} is already OFF — skipping"
			disabledCount++
		}

	} catch (Exception e) {
		println "⚠️ Error handling ${toggle.name}: " + e.getMessage()
	}
}

println "==================================="
println "Toggles turned OFF : ${enabledCount}"
println "Already OFF        : ${disabledCount}"



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_you_are_required_onechannel'), 30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_you_are_required_onechannel'), 'You are required to choose at least one channel')

Mobile.delay(1)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/btn_toggle_sms'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/btn_toggle_call'), 30)

Mobile.delay(2)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/btn_continue'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_enterpassword_continue'), 30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_enterpassword_continue'), 'Enter your passcode to continue')

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/set_password_firstdigit'), 30)

Mobile.delay(3)

for (char c : password.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

// ✅ Dismiss keyboard using PointerInput
//hideIOSKeyboard(driver)
Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_communication_updated'), 30)
Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_communication_updated'), 'Marketing communication updated')

Mobile.closeApplication()

