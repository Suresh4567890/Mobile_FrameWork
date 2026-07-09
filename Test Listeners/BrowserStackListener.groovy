import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.annotation.BeforeTestSuite
import com.kms.katalon.core.annotation.AfterTestSuite
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.context.TestSuiteContext
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import org.openqa.selenium.JavascriptExecutor
import io.appium.java_client.AppiumDriver
import internal.GlobalVariable as GlobalVariable
import java.net.HttpURLConnection
import java.net.URL

class BrowserStackListener {

	static String currentTestCaseName = ""
	static String savedSessionId = ""

	// =========================================================
	// BEFORE EACH TC — Always start a fresh session
	// =========================================================
	@BeforeTestCase
	def beforeTestCase(TestCaseContext testCaseContext) {
		currentTestCaseName = testCaseContext.getTestCaseId().tokenize('/').last()
		println "========================================="
		println "Test Started  : " + currentTestCaseName
		println "========================================="

		try {
			println "Starting new BrowserStack session for: " + currentTestCaseName
			Mobile.startApplication(GlobalVariable.apk_path, false)
			Mobile.delay(5)

			AppiumDriver driver = (AppiumDriver) MobileDriverFactory.getDriver()
			savedSessionId = driver.getSessionId().toString()
			println "Session started. ID: " + savedSessionId

			// Set TC name on BrowserStack dashboard
			((JavascriptExecutor) driver).executeScript(
				"browserstack_executor: {\"action\": \"setSessionName\", \"arguments\": {\"name\": \"" + currentTestCaseName + "\"}}"
			)
			println "BrowserStack session name set: " + currentTestCaseName

		} catch (Throwable t) {
			println "BeforeTestCase error: " + t.getMessage()
		}
	}

	// =========================================================
	// AFTER EACH TC — Update BS status, then ALWAYS close session
	// =========================================================
	@AfterTestCase
	def afterTestCase(TestCaseContext testCaseContext) {
		String status = testCaseContext.getTestCaseStatus()
		println "========================================="
		println "Test Finished : " + currentTestCaseName + " | " + status
		println "========================================="

		// Capture session ID if missing
		if (!savedSessionId) {
			try {
				AppiumDriver driver = (AppiumDriver) MobileDriverFactory.getDriver()
				savedSessionId = driver.getSessionId().toString()
			} catch (Throwable t) {
				println "Cannot get session ID — skipping BS status update"
			}
		}

		// ✅ Update BrowserStack pass/fail status
		if (savedSessionId) {
			updateBrowserStackStatus(savedSessionId, status)
			savedSessionId = ""
		}

		// ✅ ALWAYS close session after every TC — single or suite
		println "Closing BrowserStack session..."
		try {
			AppiumDriver driver = (AppiumDriver) MobileDriverFactory.getDriver()
			if (driver != null) {
				driver.quit()
				println "Session closed. Next TC will open a fresh session."
			}
		} catch (Exception e) {
			println "Error closing session: " + e.getMessage()
		}
	}

	// =========================================================
	// SUITE hooks — No session management needed here anymore
	// =========================================================
	@BeforeTestSuite
	def beforeTestSuite(TestSuiteContext testSuiteContext) {
		String suiteName = testSuiteContext.getTestSuiteId().tokenize('/').last()
		println "========================================="
		println "Suite Started : " + suiteName
		println "========================================="
		// Do NOT start session here — each TC manages its own
	}

	@AfterTestSuite
	def afterTestSuite(TestSuiteContext testSuiteContext) {
		String suiteName = testSuiteContext.getTestSuiteId().tokenize('/').last()
		println "========================================="
		println "Suite Finished: " + suiteName
		println "========================================="
		// No session to close here — already closed after last TC
	}

	// =========================================================
	// HELPER — Update BrowserStack pass/fail via REST API
	// =========================================================
	private void updateBrowserStackStatus(String sessionId, String status) {
		String bsStatus = (status == "PASSED") ? "passed" : "failed"
		String reason   = currentTestCaseName + " - " + status
		boolean restSuccess = false

		// Primary: REST API
		try {
			String bsUser = GlobalVariable.browserstackUsername
			String bsKey  = GlobalVariable.browserstackAccessKey
			String apiUrl = "https://api.browserstack.com/app-automate/sessions/${sessionId}.json"

			HttpURLConnection connection = (HttpURLConnection) new URL(apiUrl).openConnection()
			connection.setRequestMethod("PUT")
			connection.setDoOutput(true)
			connection.setRequestProperty("Content-Type", "application/json")
			connection.setRequestProperty("Authorization", "Basic " + "${bsUser}:${bsKey}".bytes.encodeBase64().toString())

			String body = "{\"status\": \"${bsStatus}\", \"reason\": \"${reason}\", \"name\": \"${currentTestCaseName}\"}"
			connection.getOutputStream().write(body.bytes)
			connection.getOutputStream().flush()
			connection.getOutputStream().close()

			int responseCode = connection.getResponseCode()
			if (responseCode == 200) {
				println "BrowserStack status updated: ${bsStatus.toUpperCase()} (HTTP ${responseCode})"
				restSuccess = true
			} else {
				println "REST API responded HTTP ${responseCode}"
			}
			connection.disconnect()

		} catch (Exception e) {
			println "REST API failed: " + e.getMessage()
		}

		// Fallback: JS Executor
		if (!restSuccess) {
			try {
				AppiumDriver driver = (AppiumDriver) MobileDriverFactory.getDriver()
				((JavascriptExecutor) driver).executeScript(
					"browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\": \"${bsStatus}\", \"reason\": \"${reason}\"}}"
				)
				println "BrowserStack JS fallback updated: ${bsStatus.toUpperCase()}"
			} catch (Exception e) {
				println "JS executor fallback failed: " + e.getMessage()
			}
		}
	}
}