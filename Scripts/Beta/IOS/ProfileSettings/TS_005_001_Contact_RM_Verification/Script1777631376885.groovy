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
//Precondition   executing in automation 1 (credential)
WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)


//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/lnk_contactRM'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/lnk_contactRM'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/txt_fullNameRM'), 30)
String fullNameRM = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/txt_fullNameRM'), 20)
println(fullNameRM)
Mobile.verifyEqual(fullNameRM, "GHAN1205 (RM)")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/txt_emailRM'), 30)
String emailRM = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/txt_emailRM'), 20)
println(emailRM)
Mobile.verifyEqual(emailRM, "Customer.support@eib.com")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/txt_phoneRM'), 30)
String phoneRM = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/txt_phoneRM'), 20)
println(phoneRM)
Mobile.verifyEqual(phoneRM, "+97104231777")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/txt_introRM'), 30)
String IntroRM = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/txt_introRM'), 20)
println(IntroRM)
Mobile.verifyEqual(IntroRM, "Direct contact details for relationship manager are not available. For support, please reach out to customer service")







//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/btn_back'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/btn_back'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/btn_sendEmail_RM'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/btn_sendEmail_RM'), 30)

Mobile.delay(3) // Wait for Gmail to open
Mobile.takeScreenshot()
Mobile.delay(2)
//Mobile.pressBack()
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/btn_call_RM'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_contactRM/btn_call_RM'), 30)
//Mobile.delay(2)
Mobile.takeScreenshot()
Mobile.delay(2)

Mobile.closeApplication()