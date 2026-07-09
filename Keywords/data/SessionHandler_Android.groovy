package data

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ObjectRepository as ObjectRepository
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.annotation.Keyword
import io.appium.java_client.AppiumDriver as AppiumDriver
import internal.GlobalVariable as GlobalVariable

class SessionHandler_Android {

	@Keyword
	static void handleSessionExpiry() {

		AppiumDriver driver = MobileDriverFactory.getDriver()
		String password = GlobalVariable.password

		try {
			if (Mobile.waitForElementPresent(ObjectRepository.findTestObject('Beta/Android/Pages/Savings Account Open/btn_cheques book request'), 10, FailureHandling.OPTIONAL)) {
				println('Bank screen loaded successfully — checking for delayed session expiry')

				// Extra check — even if bank screen loaded, session expiry toast may still appear
				Mobile.delay(3)

				// Check if login screen appeared after toast
				if (Mobile.waitForElementPresent(ObjectRepository.findTestObject('Beta/Android/Home/txt_input_password'), 5, FailureHandling.OPTIONAL)) {
					println('Session expiry detected after bank screen — redirected to login')
					performReLogin(driver, password)
				} else {
					println('No session expiry — bank screen stable, continuing')
				}
			} else {
				println('Bank screen not loaded — session expiry detected immediately, attempting re-login')
				Mobile.delay(3)
				performReLogin(driver, password)
			}
		} catch (Exception e) {
			println('Session expiry handler error: ' + e.getMessage())

			// ================= FALLBACK RE-LOGIN =================
			try {
				println('Attempting fallback re-login...')
				Mobile.delay(3)
				performReLogin(driver, password)
			} catch (Exception ex) {
				println('Fallback re-login also failed: ' + ex.getMessage())
				KeywordUtil.markFailed('Session expiry recovery failed: ' + ex.getMessage())
			}
		}
	}

	// ================= PRIVATE RE-LOGIN METHOD =================
	private static void performReLogin(AppiumDriver driver, String password) {

		Mobile.waitForElementPresent(ObjectRepository.findTestObject('Beta/Android/Home/txt_input_password'), 30)
		Mobile.delay(2)

		// Tap login button first to confirm screen is active
		Mobile.tap(ObjectRepository.findTestObject('Beta/Android/Home/btn_Login'), 30)
		Mobile.delay(2)

		// Check passcode required msg appears — confirms screen active
		if (Mobile.waitForElementPresent(ObjectRepository.findTestObject('Beta/Android/Home/txt_validate passcode is required msg'), 5, FailureHandling.OPTIONAL)) {
			println('Login screen confirmed active')
		}
		Mobile.delay(1)

		// Tap password field
		Mobile.tap(ObjectRepository.findTestObject('Beta/Android/Home/txt_input_password'), 30)
		Mobile.delay(2)

		// Clear any existing text
		Mobile.clearText(ObjectRepository.findTestObject('Beta/Android/Home/txt_input_password'), 30)
		Mobile.delay(1)

		// Tap again to re-focus
		Mobile.tap(ObjectRepository.findTestObject('Beta/Android/Home/txt_input_password'), 30)
		Mobile.delay(2)

		// Type password character by character
		for (int rp = 0; rp < password.length(); rp++) {
			driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(rp))])
			Thread.sleep(500)
		}

		Mobile.delay(2)
		try {
			Mobile.hideKeyboard()
		} catch (Exception e) {
			println('Keyboard already hidden: ' + e.getMessage())
		}
		Mobile.delay(2)

		// Tap login button
		Mobile.waitForElementPresent(ObjectRepository.findTestObject('Beta/Android/Home/btn_Login'), 30)
		Mobile.tap(ObjectRepository.findTestObject('Beta/Android/Home/btn_Login'), 30)
		Mobile.delay(3)

		// Navigate back to bank
		Mobile.waitForElementPresent(ObjectRepository.findTestObject('Beta/Android/Menu/btn_Dashboard_Bank icon'), 60)
		Mobile.tap(ObjectRepository.findTestObject('Beta/Android/Menu/btn_Dashboard_Bank icon'), 60)
		Mobile.delay(3)

		Mobile.verifyElementExist(ObjectRepository.findTestObject('Beta/Android/Pages/Savings Account Open/btn_cheques book request'), 30)
		println('Re-login successful — back on Bank screen')
	}
}