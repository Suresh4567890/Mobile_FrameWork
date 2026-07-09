package mobile

import groovy.json.JsonSlurper
import org.openqa.selenium.remote.DesiredCapabilities
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import io.appium.java_client.ios.IOSDriver
import java.net.URL

class DriverManager {

	static void startDriverFromJson(String jsonPath) {
		def jsonFile = new File(jsonPath)
		if (!jsonFile.exists()) {
			throw new Exception("❌ JSON file not found at path: ${jsonPath}")
		}

		def json = new JsonSlurper().parse(jsonFile)

		Map<String, Object> caps = new HashMap<>()
		Map<String, Object> bstackOptions = new HashMap<>()

		// Keys that need appium: prefix for W3C compliance
		List<String> appiumKeys = [
			'app', 'automationName', 'deviceName',
			'platformVersion', 'bundleId', 'udid',
			'newCommandTimeout', 'noReset', 'fullReset'
		]

		// Keys NOT allowed in bstack:options
		List<String> excludeFromBstack = [
			'user', 'key'
		]

		json.each { key, value ->
			String keyStr = key.toString()

			if (keyStr.startsWith("browserstack.")) {
				String newKey = keyStr.replace("browserstack.", "")
				// Skip user and key — credentials are in URL
				if (!excludeFromBstack.contains(newKey)) {
					bstackOptions.put(newKey, value)
					println "bstack:options → ${newKey} = ${value}"
				}
			} else if (appiumKeys.contains(keyStr)) {
				String appiumKey = "appium:" + keyStr
				caps.put(appiumKey, value)
				println "Setting appium cap: ${appiumKey} = ${value}"
			} else {
				caps.put(keyStr, value)
				println "Setting cap: ${keyStr} = ${value}"
			}
		}

		// Add bstack:options only if not empty
		if (!bstackOptions.isEmpty()) {
			caps.put("bstack:options", bstackOptions)
			println "bstack:options = ${bstackOptions}"
		}

		DesiredCapabilities desiredCaps = new DesiredCapabilities(caps)

		// ✅ Credentials in URL — no need in caps
		String remoteUrl = "https://anandusl_uPUK6O:ZKRM1ECsqxUoLrUCG9pS@hub.browserstack.com/wd/hub"
		println "Connecting to BrowserStack: ${remoteUrl}"

		IOSDriver driver = new IOSDriver(new URL(remoteUrl), desiredCaps)
		MobileDriverFactory.setDriver(driver)
		println "✅ Driver started successfully"
	}
}