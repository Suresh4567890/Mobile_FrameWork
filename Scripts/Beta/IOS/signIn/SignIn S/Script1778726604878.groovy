import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import io.appium.java_client.ios.IOSDriver as IOSDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import org.openqa.selenium.interactions.PointerInput
import org.openqa.selenium.interactions.Sequence
import org.openqa.selenium.interactions.Pause
import java.time.Duration

String username = GlobalVariable.username
String password = GlobalVariable.password

Mobile.startApplication(GlobalVariable.apk_path, false)

IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/btnSignIn'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/btnSignIn'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/txtbxUserId'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/txtbxUserId'), 30)
Mobile.delay(3)

// ✅ Type username using sendKeys
for (char c : username.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

// ✅ Dismiss keyboard using PointerInput (iOS safe)
//hideIOSKeyboard(driver)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/keyDone'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/keyDone'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/btnContinue'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/btnContinue'), 30)

//Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Login/Sigin/done'), 30)
//Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Login/Sigin/done'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/txtbxPswdFirst'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/txtbxPswdFirst'), 30)
Mobile.delay(1)
// ✅ Type password using sendKeys
for (char c : password.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/btnSignIn2'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/txtbxPswdFirst'), 30)


try {
	if (Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/disable_faceId'), 5)) {
		Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/disable_faceId'), 5)
	}
} catch (Exception e) {
	println("Face ID prompt not present, skipping... " + e.getMessage())
}





