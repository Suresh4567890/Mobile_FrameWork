import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import org.openqa.selenium.JavascriptExecutor

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import io.appium.java_client.android.AndroidDriver



// ✅ Only this import needed for BrowserStack session naming


String username = GlobalVariable.username

String password = GlobalVariable.password

Mobile.startApplication(GlobalVariable.apk_path, false)

//Set BrowserStack session name right after startApplication
try {

	JavascriptExecutor js = (JavascriptExecutor) MobileDriverFactory.getDriver()
	js.executeScript(
		"browserstack_executor: {\"action\": \"setSessionName\", \"arguments\": {\"name\": \"TC_001_Signin_From_Login\"}}"
	)
	println "Session name set!"
} catch (Exception e) {
	println "Error: " + e.getMessage()

	JavascriptExecutor js = ((MobileDriverFactory.getDriver()) as JavascriptExecutor)

	js.executeScript('browserstack_executor: {"action": "setSessionName", "arguments": {"name": "TC_001_Signin_From_Login"}}')

	println('✅ Session name set!')

}
catch (Exception e) {
	println('⚠️ Error: ' + e.getMessage())
}

//Reuse same driver — no need to get it again
AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_SignIn'),
	30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_SignIn'), 5)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_userId'),
	30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_userId'), 30)

Mobile.delay(3)

for (int i = 0; i < username.length(); i++) {
	driver.executeScript('mobile: type', [('text') : String.valueOf(username.charAt(i))])

	Thread.sleep(500)
}

try {
	Mobile.hideKeyboard()
}
catch (Exception e) {
	e.printStackTrace()
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_userId_continue'),
	30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_userId_continue'), 30)

WebUI.delay(4)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_first passsword digit'),
	30)

Mobile.delay(3)

for (int i = 0; i < password.length(); i++) {
	driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(i))])

	Thread.sleep(500)
}

try {
	Mobile.hideKeyboard()
}
catch (Exception e) {
	e.printStackTrace()
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_password _second signIn'),
	30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_password _second signIn'),
	30)

boolean isPresent = Mobile.verifyElementVisible(findTestObject('Alpha/Android_Browserstack/Login/btn_Toverify_HomePage'),30,FailureHandling.OPTIONAL)

if (isPresent) {
	println("User is on HomePage Successfully")
} else {
	println("User is not in HomePage")
}
