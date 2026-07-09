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
// new ones
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import io.appium.java_client.ios.IOSDriver
//import io.appium.java_client.MobileElement

WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)
//Execution done by login credential automation 1

IOSDriver driver = MobileDriverFactory.getDriver()



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)


//i need to add a try catch mentioning a particular action



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/lnk_currentAccount'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/lnk_currentAccount'), 30)
//


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/txtCurrentBalance'), 30)
String current_balance = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/txtCurrentBalance'), 20)
println(current_balance)

//// Clean and parse the balance value
double balanceValue = Double.parseDouble(current_balance.replaceAll('[^0-9.]', ''))

// Assert balance is greater than or equal to 0
assert balanceValue >= 0
//

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/txt_MaskedBalance'), 30)
String MaskedBalance = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/txt_MaskedBalance'), 20)
println(MaskedBalance)


Mobile.takeScreenshot()

Mobile.verifyEqual(MaskedBalance, "• • • •")
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/eyeiconEffectiveBalance'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/eyeiconEffectiveBalance'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/txtEffectiveBalance'), 30)
String txtEffectiveBalance = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/txtEffectiveBalance'), 20)
println(txtEffectiveBalance)

// Clean and parse the effective balance value
double effectiveBalanceValue = Double.parseDouble(txtEffectiveBalance.replaceAll('[^0-9.]', ''))

// Assert effective balance is greater than or equal to 0
assert effectiveBalanceValue >= 0
Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/eyeiconEffectiveBalance'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/eyeiconEffectiveBalance'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/txtEffectiveBalance'), 30)
String MaskedBalance2 = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_maskUnmasking/txtEffectiveBalance'), 5)
println(MaskedBalance2)

Mobile.verifyEqual(MaskedBalance2, "• • • •")
// At the end of each test case
//CustomKeywords.'sessionClose.BrowserStackHelper.closeAndStopSession'("passed")
Mobile.closeApplication()