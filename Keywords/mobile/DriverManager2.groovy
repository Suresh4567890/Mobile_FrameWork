package mobile

import groovy.json.JsonSlurper

import org.openqa.selenium.remote.DesiredCapabilities

import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory

import io.appium.java_client.android.AndroidDriver

import java.net.URL

class DriverManager2 {

	static void startDriverFromJson(String jsonPath) {

		def jsonFile = new File(jsonPath)

		if (!jsonFile.exists()) {
			throw new Exception("❌ JSON file not found at path: ${jsonPath}")
		}

		def json = new JsonSlurper().parse(jsonFile)

		Map<String, Object> caps = new HashMap<>()
		Map<String, Object> bstackOptions = new HashMap<>()

		// Keys needing appium: prefix
		List<String> appiumKeys = [
			'app',
			'automationName',
			'deviceName',
			'platformVersion',
			'appPackage',
			'appActivity',
			'udid',
			'newCommandTimeout',
			'noReset',
			'fullReset'
		]

		// Exclude credentials from bstack options
		List<String> excludeFromBstack = [
			'user',
			'key'
		]

		json.each { key, value ->

			String keyStr = key.toString()

			// BrowserStack capabilities
			if (keyStr.startsWith("browserstack.")) {

				String newKey = keyStr.replace("browserstack.", "")

				if (!excludeFromBstack.contains(newKey)) {

					bstackOptions.put(newKey, value)

					println "bstack:options → ${newKey} = ${value}"
				}

			}

			// Appium capabilities
			else if (appiumKeys.contains(keyStr)) {

				String appiumKey = "appium:" + keyStr

				caps.put(appiumKey, value)

				println "Setting appium cap: ${appiumKey} = ${value}"
			}

			// Normal capabilities
			else {

				caps.put(keyStr, value)

				println "Setting cap: ${keyStr} = ${value}"
			}
		}

		// Add BrowserStack options
		if (!bstackOptions.isEmpty()) {

			caps.put("bstack:options", bstackOptions)

			println "bstack:options = ${bstackOptions}"
		}

		// Recommended for native app testing
		caps.put("browserName", "")

		DesiredCapabilities desiredCaps =
			new DesiredCapabilities(caps)

		// BrowserStack URL
		String remoteUrl =
			"https://anandusl_uPUK6O:ZKRM1ECsqxUoLrUCG9pS@hub.browserstack.com/wd/hub"

		println "Connecting to BrowserStack..."

		AndroidDriver driver =
			new AndroidDriver(
				new URL(remoteUrl),
				desiredCaps
			)

		MobileDriverFactory.setDriver(driver)

		println "✅ Android Driver started successfully"
	}
}