package data

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import io.appium.java_client.AppiumDriver as AppiumDriver
import io.appium.java_client.android.AndroidDriver as AndroidDriver

class AppStabilityKeywords {

	// ================= SHARED STATE =================
	// Holds the watchdog thread and app package across keyword calls
	static Thread watchdogThread = null
	static String appPackage = null
	static AndroidDriver androidDriver = null

	// =================================================
	// KEYWORD 1 — startWatchdog
	// Call this ONCE at the start of every test case,
	// right after login / driver is ready.
	//
	// Usage in test case:
	//   CustomKeywords.'utils.AppStabilityKeywords.startWatchdog'()
	// =================================================
	@Keyword
	static void startWatchdog() {
		try {
			AppiumDriver driver = MobileDriverFactory.getDriver()
			androidDriver = (AndroidDriver) driver

			// Detect the app package dynamically
			appPackage = androidDriver.getCurrentPackage()
			println('✅ [Watchdog] App package detected: ' + appPackage)

			// Stop any previously running watchdog before starting a new one
			stopWatchdog()

			// Start background thread — checks every 5 seconds
			watchdogThread = Thread.start {
				while (!Thread.currentThread().isInterrupted()) {
					try {
						Thread.sleep(5000)

						String currentPackage = androidDriver.getCurrentPackage()

						if (currentPackage != appPackage) {
							println('⚠️ [Watchdog] App crashed! Current: ' + currentPackage + ' — Reactivating...')
							androidDriver.activateApp(appPackage)
							Thread.sleep(4000)
							println('✅ [Watchdog] App reactivated successfully.')
						}
					} catch (InterruptedException e) {
						println('✅ [Watchdog] Stopped cleanly.')
						break
					} catch (Exception e) {
						println('⚠️ [Watchdog] Non-fatal error: ' + e.getMessage())
					}
				}
			}

			println('✅ [Watchdog] Started successfully.')
		} catch (Exception e) {
			KeywordUtil.markWarning('[Watchdog] Failed to start: ' + e.getMessage())
		}
	}

	// =================================================
	// KEYWORD 2 — stopWatchdog
	// Call this ONCE at the END of every test case.
	// Stops the background thread cleanly.
	//
	// Usage in test case:
	//   CustomKeywords.'utils.AppStabilityKeywords.stopWatchdog'()
	// =================================================
	@Keyword
	static void stopWatchdog() {
		try {
			if (watchdogThread != null && watchdogThread.isAlive()) {
				watchdogThread.interrupt()
				watchdogThread.join()
				watchdogThread = null
				println('✅ [Watchdog] Terminated.')
			}
		} catch (Exception e) {
			println('⚠️ [Watchdog] Stop error (non-fatal): ' + e.getMessage())
		}
	}

	// =================================================
	// KEYWORD 3 — ensureAppActive
	// Call this before every major navigation step.
	// Instantly reactivates the app if it crashed/lost focus.
	//
	// Usage in test case:
	//   CustomKeywords.'utils.AppStabilityKeywords.ensureAppActive'()
	// =================================================
	@Keyword
	static void ensureAppActive() {
		try {
			if (androidDriver == null || appPackage == null) {
				println('⚠️ [ensureAppActive] Watchdog not started. Call startWatchdog() first.')
				return
			}

			String currentPackage = androidDriver.getCurrentPackage()

			if (currentPackage != appPackage) {
				println('⚠️ [ensureAppActive] App not in foreground. Reactivating...')
				androidDriver.activateApp(appPackage)
				Thread.sleep(3000)
				println('✅ [ensureAppActive] App reactivated.')
			}
		} catch (Exception e) {
			println('⚠️ [ensureAppActive] Error — attempting reactivation: ' + e.getMessage())
			try {
				androidDriver.activateApp(appPackage)
				Thread.sleep(3000)
			} catch (Exception ex) {
				KeywordUtil.markWarning('[ensureAppActive] Reactivation failed: ' + ex.getMessage())
			}
		}
	}
}
