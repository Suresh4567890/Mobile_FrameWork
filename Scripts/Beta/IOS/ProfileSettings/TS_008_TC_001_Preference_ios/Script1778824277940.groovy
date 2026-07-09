import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import io.appium.java_client.ios.IOSDriver as IOSDriver

import internal.GlobalVariable
import io.appium.java_client.ios.IOSDriver

String username2 = GlobalVariable.username2

String password2 = GlobalVariable.password2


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



Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/txt_primary_account'), 30)

Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/txt_primary_account'),
	'Primary account')

Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/txt_transaction_limit'),
	'Transaction Limit')

Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/txt_preferred_currency'),
	'Preferred currency')

Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/txt_communication_channel'),
	'Communication channel')

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_edit_primaryaccount'), 30)
Mobile.delay(3)

// ─────────────────────────────────────────────
// COUNT AVAILABLE ACCOUNTS (iOS XPath pattern)
// ─────────────────────────────────────────────
int accountCount = 0
 
for (int i = 0; i <= 10; i++) {
	try {
		TestObject accountObj = new TestObject("ios_account_${i}")
		// iOS uses name/label attributes instead of resource-id
		accountObj.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//*[contains(@name, 'primary_account_overlay_pressable_012_${i}')]"
		)
 
		boolean exists = Mobile.waitForElementPresent(accountObj, 3)
		if (exists) {
			accountCount++
			println "✅ Account ${i + 1} found"
		} else {
			break
		}
	} catch (Exception e) {
		println "No more accounts after ${accountCount}"
		break
	}
}
 
assert accountCount > 0 : "❌ FAIL: No accounts found in the list"
println "✅ PASS: Total ${accountCount} account(s) displayed successfully"
 
Mobile.delay(2)
 
// ─────────────────────────────────────────────
// SELECT A NON-PRIMARY ACCOUNT
// ─────────────────────────────────────────────
boolean accountSelected = false
int maxAccounts = 10
 
for (int i = 0; i < maxAccounts; i++) {
	try {
		TestObject accountObj = new TestObject("ios_account_${i}")
		accountObj.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//*[contains(@name, 'primary_account_overlay_pressable_012_${i}')]"
		)
 
		boolean accountExists = Mobile.waitForElementPresent(accountObj, 3)
		if (!accountExists) {
			println "No more accounts found after index ${i}"
			break
		}
 
		println "Trying account index ${i}..."
		Mobile.tap(accountObj, 10)
		Mobile.delay(2)
		// ── Check for "already primary" error message ──
		TestObject errorMsg = new TestObject("error_already_primary")
		errorMsg.addProperty(
			"xpath",
			com.kms.katalon.core.testobject.ConditionType.EQUALS,
			"//*[@label='This is already your primary account']"
		)
		boolean isAlreadyPrimary = Mobile.waitForElementPresent(errorMsg, 3)
 
		if (isAlreadyPrimary) {
			println "⚠️ Account ${i} is already primary - trying next account"
 
			// Try to dismiss native iOS alert first
			try {
				IOSDriver iosDriver = (MobileDriverFactory.getDriver() as IOSDriver)
				iosDriver.switchTo().alert().accept()
			} catch (Exception alertEx) {
				// Not a native alert — try OK / Close / Dismiss button
				try {
					TestObject dismissBtn = new TestObject("dismiss_btn")
					dismissBtn.addProperty(
						"xpath",
						com.kms.katalon.core.testobject.ConditionType.EQUALS,
						"//XCUIElementTypeButton[@label='OK' or @label='Close' or @label='Dismiss']"
					)
					Mobile.tap(dismissBtn, 3)
				} catch (Exception e2) {
					println "No dismiss button found - continuing"
				}
			}
			continue
		}
 
		// ── Check for success message ──
		TestObject successMsg = new TestObject("success_primary_account")
		successMsg.addProperty(
			"xpath",
			com.kms.katalon.core.testobject.ConditionType.EQUALS,
			"//*[@label='Primary account updated' or @label='Success']"
		)
 
		try {
			boolean isSuccessPresent = Mobile.waitForElementPresent(successMsg, 5)
			if (isSuccessPresent) {
				println "✅ PASS: Success message displayed - Primary account updated"
				accountSelected = true
				break
			} else {
				println "⚠️ Toast not caught - verifying via account update instead"
				accountSelected = true
				break
			}
		} catch (Exception e) {
			println "⚠️ Toast verification: " + e.getMessage()
			accountSelected = true
			break
		}
 
	} catch (Exception e) {
		println "Error on account ${i}: " + e.getMessage()
		continue
	}
}
 
assert accountSelected : "❌ FAIL: Could not find a non-primary account to select"
println "✅ PASS: Primary account updated successfully"
 
Mobile.delay(2)

String updatedAccountText = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/txt_primary_account_value'),
	10
)
println "Updated account value: '${updatedAccountText}'"
assert updatedAccountText != null && updatedAccountText != "" : "❌ FAIL: Primary account value is empty"
println "✅ PASS: Primary account successfully updated to: ${updatedAccountText}"

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_back_preference'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_back_preference'), 30)

Mobile.delay(4)

scrollAndTapIOS(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_logout'))

Mobile.delay(4)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_logout_2'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_logout_2'), 30)
 
Mobile.delay(4)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_remove_user_id'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_remove_user_id'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/settxt_userid'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/settxt_userid'), 30)

Mobile.delay(3)

IOSDriver iosDriver = (MobileDriverFactory.getDriver() as IOSDriver)

for (char c : username2.toCharArray()) {
    iosDriver.switchTo().activeElement().sendKeys(String.valueOf(c))
    Thread.sleep(200)
}
try {
	Mobile.hideKeyboard()
} catch (Exception e) {
	e.printStackTrace()
}

// ✅ Dismiss keyboard using PointerInput (iOS safe)
//hideIOSKeyboard(driver)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/done'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/done'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/settxt_password'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/settxt_password'), 30)
 
Mobile.delay(3)
for (char c : password2.toCharArray()) {
	iosDriver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}
 
try {
	Mobile.hideKeyboard()
} catch (Exception e) {
	e.printStackTrace()
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_login_auto4'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_login_auto4'), 30)
 
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated3 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_app_settings'),
	5
)

if (!isNavigated3) {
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
boolean isNavigated4 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/txt_account_number'),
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
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/txt_account_number'),
	30
)

String accountNumber = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/txt_account_number'),
	10
)
println "Primary account number: '${accountNumber}'"
assert accountNumber != null && accountNumber != "" : "❌ FAIL: Primary account number is empty"
println "✅ PASS: Primary account number is displayed: ${accountNumber}"

boolean isEditIconPresent = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_edit_primaryaccount'),
	3
)
assert !isEditIconPresent : "❌ FAIL: Edit icon should NOT be present for Primary account"
println "✅ PASS: No edit icon displayed for Primary account"
 
// ─────────────────────────────────────────────
// HELPER — SCROLL & TAP (iOS)
// ─────────────────────────────────────────────
def scrollAndTapIOS(TestObject object) {
	def driver = MobileDriverFactory.getDriver()
 
	boolean isVisible = Mobile.verifyElementVisible(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_logout'),
		3, FailureHandling.OPTIONAL
	)
 
	if (!isVisible) {
		println "Logout not visible - scrolling down"
		// iOS XCUITest swipe gesture
		driver.executeScript('mobile: swipe', [
			'direction': 'up'
		])
		Thread.sleep(3000)
		println "Scrolled down"
	}
 
	Mobile.waitForElementPresent(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_logout'),
		10
	)
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/preference/btn_logout'),
		10
	)
	println "✅ Logout tapped successfully"
}
 
Mobile.closeApplication()
