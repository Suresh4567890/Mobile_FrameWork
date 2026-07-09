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
import org.openqa.selenium.By as By
import io.appium.java_client.AppiumDriver as AppiumDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory

String username = GlobalVariable.username
String password = GlobalVariable.password

AppiumDriver driver = ((MobileDriverFactory.getDriver()) as AppiumDriver)
println "Using existing BrowserStack session in iOS Login TC"

// ================= SIGN IN =================
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/Login/btn_Sign in'), 30)
Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/Login/btn_Sign in'), 5)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/Login/txt_input user Id'), 30)
Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/Login/txt_input user Id'), 10)
Mobile.delay(2)

// ================= ENTER USERNAME =================
for (char c : username.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(1000)
}
Mobile.delay(1)

// Dismiss keyboard — if/else instead of try/catch
if (Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/landingPage/done'), 3, FailureHandling.OPTIONAL)) {
	Mobile.tap(findTestObject('Beta/IOS/Pages/landingPage/done'), 5)
	Mobile.delay(1)
} else {
	println "Done button not visible after username — skipping"
}

// ================= CONTINUE =================
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/Login/btn_user id_Continue'), 30)
Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/Login/btn_user id_Continue'), 10)
WebUI.delay(3)

// ================= ENTER PASSWORD =================
Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/Login/txt_input password First textbox'), 10)
Mobile.delay(2)

for (char c : password.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(1000)
}
Mobile.delay(2)

// Dismiss keyboard — if/else instead of try/catch
if (Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/landingPage/done'), 3, FailureHandling.OPTIONAL)) {
	Mobile.tap(findTestObject('Beta/IOS/Pages/landingPage/done'), 5)
	Mobile.delay(1)
} else {
	println "Done button not visible after password — skipping"
}

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/Login/btn_password_SIgn In'), 30)
Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/Login/btn_password_SIgn In'), 10)

Mobile.verifyElementExist(findTestObject('Beta/IOS/Pages/Savings Account Open/Login/btn_verify_Home icon'), 30)