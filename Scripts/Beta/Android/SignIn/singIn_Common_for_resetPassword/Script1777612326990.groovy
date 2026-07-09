import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
//import io.appium.java_client.MobileElement as MobileElement
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.By as By
import org.openqa.selenium.WebElement as WebElement
//import io.appium.java_client.android.AndroidElement as AndroidElement
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

// ✅ Only this import needed for BrowserStack session naming
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor

String username = GlobalVariable.usename_reset
String password = findTestData('Profile Setting E2E').getValue('Current_Password',11)
println(password)

Mobile.startApplication(GlobalVariable.apk_path, false)

// ✅ Set BrowserStack session name right after startApplication
try {
	JavascriptExecutor js = (JavascriptExecutor) MobileDriverFactory.getDriver()
	js.executeScript(
		"browserstack_executor: {\"action\": \"setSessionName\", \"arguments\": {\"name\": \"TC_001_Signin_From_Login\"}}"
	)
	println "✅ Session name set!"
} catch (Exception e) {
	println "⚠️ Error: " + e.getMessage()
}

// ✅ Reuse same driver — no need to get it again
AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_SignIn'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_SignIn'), 5)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_userId'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_userId'), 30)

Mobile.delay(3)

for (int i = 0; i < username.length(); i++) {
	driver.executeScript('mobile: type', [('text') : String.valueOf(username.charAt(i))])
	Thread.sleep(500)
}

try {
	Mobile.hideKeyboard()
} catch (Exception e) {
	e.printStackTrace()
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_userId_continue'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_userId_continue'), 30)

WebUI.delay(4)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/commonSignIn/txt_Input_firstLetterOtp'), 30)

Mobile.delay(3)

for (int i = 0; i < password.length(); i++) {
	driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(i))])
	Thread.sleep(500)
}

try {
	Mobile.hideKeyboard()
} catch (Exception e) {
	e.printStackTrace()
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/commonSignIn/btn_signInAfterPassword'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/commonSignIn/btn_signInAfterPassword'), 30)