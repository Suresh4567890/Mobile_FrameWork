package data

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import com.kms.katalon.core.util.KeywordUtil
import io.appium.java_client.AppiumDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory

public class KeyboardUtils {

	@Keyword
	def dismissIOSKeyboard() {
		AppiumDriver driver = MobileDriverFactory.getDriver()

		try {
			// Try Done button first with short timeout
			def doneBtn = findTestObject('Object Repository/Beta/IOS/Pages/landingPage/done')

			if (Mobile.waitForElementPresent(doneBtn, 3, FailureHandling.OPTIONAL)) {
				Mobile.tap(doneBtn, 5)
				println('Keyboard dismissed via Done button')
			} else {
				// Fallback: tap outside keyboard area
				driver.executeScript('mobile: tap', [('x') : 200, ('y') : 100])
				println('Keyboard dismissed via tap outside')
			}
		} catch (Exception e) {
			println('Keyboard dismiss failed: ' + e.getMessage())
		}

		Mobile.delay(1)
	}
}
