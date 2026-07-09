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
import org.openqa.selenium.Keys

import com.kms.katalon.core.mobile.keyword.internal.MobileAbstractKeyword
// new ones
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import io.appium.java_client.android.AndroidDriver


//Execution done by login credential automation1 


WebUI.callTestCase(findTestCase('Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)
AndroidDriver driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)


Mobile.delay(4)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/lntCurrentAccount'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/lntCurrentAccount'), 30)
//

Mobile.delay(4)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/txtCurrentBalance'), 30)
String current_balance = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/txtCurrentBalance'), 20)
println(current_balance)

//// Clean and parse the balance value
double balanceValue = Double.parseDouble(current_balance.replaceAll('[^0-9.]', ''))

// Assert balance is greater than or equal to 0
assert balanceValue >= 0


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/txtMaskedEffectiveBalance'), 30)
String MaskedBalance = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/txtMaskedEffectiveBalance'), 20)
println(MaskedBalance)


Mobile.takeScreenshot()

Mobile.verifyEqual(MaskedBalance, "• • • •")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/eyeIconEffective_balance'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/eyeIconEffective_balance'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/txtEffectiveBalance'), 30)
String txtEffectiveBalance = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/txtEffectiveBalance'), 20)
println(txtEffectiveBalance)

// Clean and parse the effective balance value
double effectiveBalanceValue = Double.parseDouble(txtEffectiveBalance.replaceAll('[^0-9.]', ''))

// Assert effective balance is greater than or equal to 0
assert effectiveBalanceValue >= 0
Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/eyeIconEffective_balance'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/eyeIconEffective_balance'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/txtMaskedEffectiveBalance'), 30)
String MaskedBalance2 = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_maskUnmasking/txtMaskedEffectiveBalance'), 20)
println(MaskedBalance2)

Mobile.verifyEqual(MaskedBalance2, "• • • •")
// At the end of each test case
//CustomKeywords.'sessionClose.BrowserStackHelper.closeAndStopSession'("passed")
//Mobile.closeApplication()