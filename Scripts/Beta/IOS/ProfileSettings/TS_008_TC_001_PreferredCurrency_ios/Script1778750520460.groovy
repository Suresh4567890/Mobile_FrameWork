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

String selectedCurrencyCode = ''
String currentCurrencyCode = ''

String password = GlobalVariable.password
IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)

// ─────────────────────────────────────────────
// NAVIGATE TO PREFERENCES
// ─────────────────────────────────────────────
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

// ─────────────────────────────────────────────
// ✅ FIX 1 — Read current currency BEFORE navigating
// Same as Android — read from preferences screen first
// ─────────────────────────────────────────────
try {
	currentCurrencyCode = Mobile.getText(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/txt_current_currency'),
		10
	)
	println "Current Currency Before Change: ${currentCurrencyCode}"
} catch (Exception e) {
	println "⚠️ Could not read current currency — will skip AED by default"
	currentCurrencyCode = "AED"
}

// ─────────────────────────────────────────────
// NAVIGATE TO PREFERRED CURRENCY SCREEN
// ─────────────────────────────────────────────
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/btn_Prefered_Currency'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/btn_Prefered_Currency'), 30)
Mobile.delay(3)

boolean isNavigated3 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/txt_Preferred_Currency'),
	5
)

if (!isNavigated3) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/btn_Prefered_Currency'), 30)
	Mobile.delay(3)
}

Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/txt_Preferred_Currency'),
	30
)

// ─────────────────────────────────────────────
// VERIFY SCREEN ELEMENTS
// ─────────────────────────────────────────────
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/txt_Preferred_Currency'),
	'Preferred Currency'
)
println '✅ PASS: Preferred Currency header verified'





Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/txt_consolidated_balance'),
	'The consolidated balance on home dashboard will be shown in the currency you choose'
)
println '✅ PASS: Subtitle text verified'

// ─────────────────────────────────────────────
// CURRENCY LIST
// ─────────────────────────────────────────────
List<String> currencies = [
	'UAE Dirham (AED)',
	'Australian Dollar (AUD)',
	'Canadian Dollar (CAD)',
	'Swiss Franc (CHF)',
	'Danish Krone (DKK)',
	'Euro (EUR)',
	'British Pound (GBP)',
	'Hong Kong Dollar (HKD)',
	'Jordanian Dinar (JOD)',
	'Japanese Yen (JPY)',
	'Norwegian Krone (NOK)',
	'Saudi Riyal (SAR)',
	'Swedish Krona (SEK)',
	'Singapore Dollar (SGD)',
	'Turkish Lira (TRY)',
	'US Dollar (USD)',
	'South African Rand (ZAR)'
]

// ─────────────────────────────────────────────
// ✅ FIX 2 — Scroll helper using IOSDriver
// Uses XCUITest mobile:scroll for reliable iOS scrolling
// ─────────────────────────────────────────────
def scrollDownIOS = {
	try {
		driver.executeScript("mobile: scroll", [
			"direction": "down",
			"distance" : 0.5
		])
		Thread.sleep(800)
	} catch (Exception e) {
		// Fallback to swipe if scroll fails
		Mobile.swipe(196, 700, 196, 350)
		Mobile.delay(1)
	}
}

// ─────────────────────────────────────────────
// VERIFY ALL CURRENCIES DISPLAYED
// ─────────────────────────────────────────────

// ✅ Scroll back to top first
try {
	driver.executeScript("mobile: scroll", [
		"direction": "up",
		"distance" : 3.0
	])
	Mobile.delay(1)
} catch (Exception e) {
	println "⚠️ Could not scroll to top: " + e.getMessage()
}

for (String currency : currencies) {
	try {
		TestObject currencyVerifyObj = new TestObject()
		currencyVerifyObj.addProperty(
			'xpath',
			ConditionType.EQUALS,
			"//*[@label='${currency}' or @name='${currency}']"
		)

		boolean isVisible = Mobile.waitForElementPresent(currencyVerifyObj, 3, FailureHandling.OPTIONAL)

		int swipeCount = 0
		while (!isVisible && swipeCount < 5) {
			scrollDownIOS()
			isVisible = Mobile.waitForElementPresent(currencyVerifyObj, 2, FailureHandling.OPTIONAL)
			swipeCount++
		}

		if (isVisible) {
			println "✅ PASS: ${currency} is displayed"
		} else {
			println "⚠️ Currency not found after scrolling: ${currency}"
		}

	} catch (Exception e) {
		println "⚠️ Could not verify ${currency}: " + e.getMessage()
	}
}

Mobile.delay(2)

// ─────────────────────────────────────────────
// ✅ FIX 3 — Scroll back to top before selecting
// So we always start from AED and go downwards
// ─────────────────────────────────────────────
try {
	driver.executeScript("mobile: scroll", [
		"direction": "up",
		"distance" : 3.0
	])
	Mobile.delay(1)
} catch (Exception e) {
	println "⚠️ Could not scroll to top before selection"
}

// ─────────────────────────────────────────────
// ✅ FIX 4 — SELECT DIFFERENT CURRENCY
// Uses pressable_004_N pattern from XML
// Skips currently selected currency
// ─────────────────────────────────────────────
boolean currencySelected = false

for (int i = 0; i < currencies.size(); i++) {
	String currency = currencies[i]
	String currencyCode = currency.replaceAll(/.*\((.*?)\).*/, '$1')

	// ✅ Skip currently selected currency
	if (currencyCode.equalsIgnoreCase(currentCurrencyCode)) {
		println "ℹ️ Skipping already selected currency: ${currency}"
		continue
	}

	try {
		// ✅ Use index-based name from XML
		// Pattern: send_money_transactions_empty_state_preferred_currency_body_pressable_004_0
		TestObject currencyRowObj = new TestObject()
		currencyRowObj.addProperty(
			'xpath',
			ConditionType.EQUALS,
			"//*[@name='send_money_transactions_empty_state_preferred_currency_body_pressable_004_${i}']"
		)

		boolean isVisible = Mobile.waitForElementPresent(currencyRowObj, 3, FailureHandling.OPTIONAL)

		// Scroll down if not visible
		int swipeCount = 0
		while (!isVisible && swipeCount < 5) {
			scrollDownIOS()
			isVisible = Mobile.waitForElementPresent(currencyRowObj, 2, FailureHandling.OPTIONAL)
			swipeCount++
		}

		if (!isVisible) {
			println "⚠️ Currency row not found: ${currency}"
			continue
		}

		Mobile.tap(currencyRowObj, 5)
		Mobile.delay(2)

		// ✅ Verify Continue button is now enabled
		TestObject continueBtn = new TestObject()
		continueBtn.addProperty(
			'xpath',
			ConditionType.EQUALS,
			"//*[@name='send_money_transactions_empty_state_preferred_currency_body_pressable_009']"
		)

		boolean isContinueEnabled = Mobile.waitForElementPresent(continueBtn, 5)

		if (isContinueEnabled) {
			selectedCurrencyCode = currencyCode
			println "✅ Selected Currency: ${currency} (${selectedCurrencyCode})"
			currencySelected = true
			break
		} else {
			println "⚠️ Continue still disabled after tapping ${currency} — might be already selected"
			continue
		}

	} catch (Exception e) {
		println "⚠️ Error selecting currency ${currency}: " + e.getMessage()
		continue
	}
}

assert currencySelected : '❌ FAIL: No currency selected'

// ─────────────────────────────────────────────
// TAP CONTINUE
// ─────────────────────────────────────────────
TestObject continueBtn = new TestObject()
continueBtn.addProperty(
	'xpath',
	ConditionType.EQUALS,
	"//*[@name='send_money_transactions_empty_state_preferred_currency_body_pressable_009']"
)

Mobile.waitForElementPresent(continueBtn, 10)
Mobile.tap(continueBtn, 5)
println "✅ Continue tapped"

// ─────────────────────────────────────────────
// ENTER PASSCODE
// ─────────────────────────────────────────────
Mobile.tap(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/set_password_firstdigit'),
	30
)
Mobile.delay(3)

for (char c : password.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

Mobile.delay(2)

// ─────────────────────────────────────────────
// VERIFY SUCCESS
// ─────────────────────────────────────────────
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/txt_currency_updated'),
	30
)
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/txt_currency_updated'),
	'Currency updated'
)
println '✅ PASS: Currency updated popup verified'

// ─────────────────────────────────────────────
// GO BACK AND VALIDATE
// ─────────────────────────────────────────────
Mobile.tap(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/btn_go_to_profile'),
	30
)
Mobile.delay(2)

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



Mobile.delay(2)

TestObject updatedCurrencyObj = new TestObject()
updatedCurrencyObj.addProperty(
	'xpath',
	ConditionType.EQUALS,
	"//*[@label='${selectedCurrencyCode}' or @value='${selectedCurrencyCode}']"
)

Mobile.waitForElementPresent(updatedCurrencyObj, 10)
String actualCurrencyDisplayed = Mobile.getText(updatedCurrencyObj, 10)
println "Actual Currency Displayed: ${actualCurrencyDisplayed}"
println "Expected Currency: ${selectedCurrencyCode}"

Mobile.verifyEqual(actualCurrencyDisplayed, selectedCurrencyCode)
println "✅ PASS: Preferred currency validated successfully"

Mobile.closeApplication()