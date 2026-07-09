import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.interactions.Actions
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import internal.GlobalVariable
import io.appium.java_client.android.AndroidDriver
 
// Get credentials
String username = GlobalVariable.username
String password = GlobalVariable.password
 
// Start application (BrowserStack)
Mobile.startApplication(GlobalVariable.apk_path, false)
 
// ✅ Set BrowserStack session name
try {
	JavascriptExecutor js = (JavascriptExecutor) MobileDriverFactory.getDriver()
	js.executeScript(
		"browserstack_executor: {\"action\": \"setSessionName\", \"arguments\": {\"name\": \"TC_001_Signin_From_Login\"}}"
	)
	println "Session name set!"
} catch (Exception e) {
	println "Error setting session name: " + e.getMessage()
}
 
// Get driver
AndroidDriver driver = (AndroidDriver) MobileDriverFactory.getDriver()
 
// Wait and tap Sign In
Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_SignIn'), 30)
Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_SignIn'), 10)
 
// Enter Username
Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_userId'), 30)
Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_userId'), 10)
Mobile.delay(2)
 
// Type username character by character (BrowserStack compatible)
for (int i = 0; i < username.length(); i++) {
	driver.executeScript('mobile: type', ['text': String.valueOf(username.charAt(i))])
	Thread.sleep(300)
}
 
// Extra wait after typing to ensure all characters are entered
Mobile.delay(2)
 
// ✅ Robust keyboard dismissal after username - Method 1: hideKeyboard()
try {
	Mobile.hideKeyboard()
	Mobile.delay(2)
	println "Username keyboard - Method 1 success: hideKeyboard()"
} catch (Exception e) {
	println "Username keyboard - Method 1 failed: " + e.getMessage()
}
 
// ✅ Robust keyboard dismissal after username - Method 2: executeScript keycode
try {
	driver.executeScript("mobile: pressKey", ["keycode": 4])
	Mobile.delay(2)
	println "Username keyboard - Method 2 success: keycode 4"
} catch (Exception e) {
	println "Username keyboard - Method 2 failed: " + e.getMessage()
}
 
// ✅ Robust keyboard dismissal after username - Method 3: Tap blank area using Actions
try {
	Actions actions = new Actions(driver)
	actions.moveToLocation(200, 200)
	actions.click()
	actions.perform()
	Mobile.delay(2)
	println "Username keyboard - Method 3 success: tap outside"
} catch (Exception e) {
	println "Username keyboard - Method 3 failed: " + e.getMessage()
}
 
// Extra buffer for Samsung One UI keyboard animation
Mobile.delay(4)
 
// Tap Continue
Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_userId_continue'), 30)
Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_userId_continue'), 10)
Mobile.delay(3)
 
// Enter Password
Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_first passsword digit'), 30)
Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_first passsword digit'), 10)
Mobile.delay(2)
 
// Type password character by character (BrowserStack compatible)
for (int i = 0; i < password.length(); i++) {
	driver.executeScript('mobile: type', ['text': String.valueOf(password.charAt(i))])
	Thread.sleep(300)
}
 
// Extra wait after typing to ensure all characters are entered
Mobile.delay(2)
 
// ✅ Robust keyboard dismissal after password - Method 1: hideKeyboard()
try {
	Mobile.hideKeyboard()
	Mobile.delay(2)
	println "Password keyboard - Method 1 success: hideKeyboard()"
} catch (Exception e) {
	println "Password keyboard - Method 1 failed: " + e.getMessage()
}
 
// ✅ Robust keyboard dismissal after password - Method 2: executeScript keycode
try {
	driver.executeScript("mobile: pressKey", ["keycode": 4])
	Mobile.delay(2)
	println "Password keyboard - Method 2 success: keycode 4"
} catch (Exception e) {
	println "Password keyboard - Method 2 failed: " + e.getMessage()
}
 
// ✅ Robust keyboard dismissal after password - Method 3: Tap blank area using Actions
try {
	Actions actions = new Actions(driver)
	actions.moveToLocation(200, 200)
	actions.click()
	actions.perform()
	Mobile.delay(2)
	println "Password keyboard - Method 3 success: tap outside"
} catch (Exception e) {
	println "Password keyboard - Method 3 failed: " + e.getMessage()
}
 
// Extra buffer for Samsung One UI keyboard animation
Mobile.delay(4)
 
// Tap Sign In (final)
Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_password _second signIn'), 30)
Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_password _second signIn'), 10)
 
println "Login flow executed successfully"