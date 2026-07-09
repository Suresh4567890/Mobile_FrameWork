package data

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.annotation.Keyword
import io.appium.java_client.android.AndroidDriver

class MobileActions {

	@Keyword
	def enterTextSmart(TestObject object, String text, int delayMs = 300) {

		Mobile.tap(object, 5)
		Thread.sleep(800)

		AndroidDriver driver = (AndroidDriver) MobileDriverFactory.getDriver()

		boolean isBrowserStack = driver.getCapabilities().getCapability("deviceName") != null

		for (int i = 0; i < text.length(); i++) {

			String ch = String.valueOf(text.charAt(i))

			if (isBrowserStack) {
				driver.executeScript("mobile: type", [ text: ch ])
			} else {
				String command = "adb shell input text " + ch
				Runtime.getRuntime().exec(command).waitFor()
			}

			Thread.sleep(delayMs)
		}
	}
}
