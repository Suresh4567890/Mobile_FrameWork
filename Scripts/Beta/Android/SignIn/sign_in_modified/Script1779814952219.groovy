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

String username = GlobalVariable.username
String password = GlobalVariable.password

Mobile.startApplication(GlobalVariable.apk_path, false)

try {
	JavascriptExecutor js = (JavascriptExecutor) MobileDriverFactory.getDriver()
	js.executeScript(
		"browserstack_executor: {\"action\": \"setSessionName\", \"arguments\": {\"name\": \"TC_001_Signin_From_Login\"}}"
	)
	println "✅ Session name set!"
} catch (Exception e) {
	println "⚠️ Error: " + e.getMessage()
}

AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_SignIn'), 30)
Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_SignIn'), 5)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_userId'), 30)
Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_userId'), 30)
Mobile.delay(3)

// ✅ Type full username at once
driver.executeScript('mobile: type', [('text'): username])
Mobile.delay(1)

// ✅ Verify username typed correctly
String typedUsername = Mobile.getText(
	findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_userId'),
	5
)
println "Typed username: '${typedUsername}'"

if (!typedUsername.equalsIgnoreCase(username)) {
	println "⚠️ Username mismatch — clearing and retyping char by char"
	Mobile.clearText(
		findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_userId'),
		5
	)
	Mobile.delay(1)
	for (int i = 0; i < username.length(); i++) {
		driver.executeScript('mobile: type', [('text'): String.valueOf(username.charAt(i))])
		Thread.sleep(800)
	}
	Mobile.delay(1)
}

println "✅ Username ready"

// ✅ Hide keyboard
try {
	Mobile.hideKeyboard()
	Mobile.delay(1)
} catch (Exception e) {
	println "⚠️ Keyboard: " + e.getMessage()
}

// ✅ Tap Continue
Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_userId_continue'), 30)
Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_userId_continue'), 30)
println "✅ Continue tapped"

Mobile.delay(5)

// ✅ Wait for password screen
boolean isPasswordScreenPresent = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/Android/Pages/commonSignIn/txt_Input_firstLetterOtp'),
	15
)

if (!isPasswordScreenPresent) {
	println "⚠️ Password screen not found — retrying Continue"
	try {
		Mobile.tap(
			findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_userId_continue'),
			10
		)
	} catch (Exception e) {
		println "⚠️ Continue not found"
	}
	Mobile.delay(5)
	isPasswordScreenPresent = Mobile.waitForElementPresent(
		findTestObject('Object Repository/Beta/Android/Pages/commonSignIn/txt_Input_firstLetterOtp'),
		15
	)
}

assert isPasswordScreenPresent : "❌ FAIL: Password screen did not appear"
println "✅ Password screen appeared"

// ✅ Type password
Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/commonSignIn/txt_Input_firstLetterOtp'), 30)
Mobile.delay(3)

// ✅ Type full password at once
driver.executeScript('mobile: type', [('text'): password])
Mobile.delay(1)
println "✅ Password typed"

try {
	Mobile.hideKeyboard()
} catch (Exception e) {
	e.printStackTrace()
}

// ✅ Tap Sign In
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/commonSignIn/btn_signInAfterPassword'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/commonSignIn/btn_signInAfterPassword'), 30)
println "✅ Sign in tapped"