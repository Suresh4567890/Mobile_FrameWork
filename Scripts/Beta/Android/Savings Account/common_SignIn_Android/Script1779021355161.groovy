import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.By as By
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

String username = GlobalVariable.username
String password = GlobalVariable.password

// ✅ Listener handles startApplication — just get existing driver here
AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)
println "✅ Using existing BrowserStack session in Android Login TC"

// ================= SIGN IN =================
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/Login/btn_Sign in'), 30)
Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/Login/btn_Sign in'), 5)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/Login/txt_input user Id'), 30)
Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/Login/txt_input user Id'), 10)
Mobile.delay(2)

// Type Username
for (int i = 0; i < username.length(); i++) {
driver.executeScript('mobile: type', [('text'): String.valueOf(username.charAt(i))])
Thread.sleep(800) // 
}
try { Mobile.hideKeyboard() } catch (Exception e) {}
Mobile.delay(2)
	
// ================= CONTINUE =================
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/Login/btn_user id_Continue'), 30)
Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/Login/btn_user id_Continue'), 10)
WebUI.delay(3)

// ================= ENTER PASSWORD =================
Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/Login/txt_input password First textbox'), 10)
Mobile.delay(2)

for (int i = 0; i < password.length(); i++) {
	driver.executeScript('mobile: type', [('text'): String.valueOf(password.charAt(i))])
	print('Password typed: ' + password.charAt(i))
	Thread.sleep(800)
}

try {
	Mobile.hideKeyboard()
} catch (Exception e) {}

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/Login/btn_password_SIgn In'), 30)
Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/Login/btn_password_SIgn In'), 10)

Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Savings Account Open/Login/btn_verify_Home icon'), 30)