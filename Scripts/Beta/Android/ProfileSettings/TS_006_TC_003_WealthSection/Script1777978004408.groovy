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
//new ones
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver

not_run: WebUI.callTestCase(findTestCase('Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

AndroidDriver driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/lnk_customerSupport'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/lnk_customerSupport'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/lnk_FaQ'), 30)

String txtFaq = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/lnk_FaQ'), 20)

println(txtFaq)

Mobile.verifyEqual(txtFaq, 'FAQs')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/lnk_FaQ'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/lnk_FaQ'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_FaqQue'), 30)

String txtFaqQue = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_FaqQue'), 20)

println(txtFaqQue)

Mobile.verifyEqual(txtFaqQue, 'What is accordion in UI design?')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/btn_expand_faq'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/btn_expand_faq'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_faq_answer'), 30)

String txtFaqAns = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_faq_answer'), 
    20)

println(txtFaqAns)

Mobile.verifyEqual(txtFaqAns, 'An accordion is a vertically stacked list of items that can be expanded or collapsed to reveal more information.')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/btn_back'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/btn_back'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/btn_back2'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/btn_back2'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/lnk_wealth'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/lnk_wealth'), 30)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_comingSoon'), 30)

String txtcomingSoon = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_comingSoon'), 
    20)

println(txtcomingSoon)

Mobile.verifyEqual(txtcomingSoon, 'Coming soon')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_wealth_heading'), 30)

String txtWealthHeading = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_wealth_heading'), 
    20)

println(txtWealthHeading)

Mobile.verifyEqual(txtWealthHeading, 'Wealth')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_wealth_content'), 30)

String txtWealthcontent = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_wealth_content'), 
    20)

println(txtWealthcontent)

Mobile.verifyEqual(txtWealthcontent, 'Wealth coming soon!')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/btn_back_wealth'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/btn_back_wealth'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_profileSettings'), 
    30)

String txtProfileSettings = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_profileSettings'), 
    5)

println(txtProfileSettings)

Mobile.verifyEqual(txtProfileSettings, 'Profile settings')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/lnk_wealth'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/lnk_wealth'), 30)

// new changes
//TestObject comingSoon = findTestObject(
//	'Object Repository/Beta/Android/Pages/profile_wealth/txt_comingSoon'
//)
//Mobile.waitForElementPresent(comingSoon, 30)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_comingSoon'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_comingSoon'), 30)

//Mobile.verifyElementExist(comingSoon, 30)
Mobile.verifyElementExist(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_comingSoon'), 30)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_comingSoon'), 30)

String txtFaqAns1 = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_wealth/txt_comingSoon'), 
    20)

println(txtFaqAns1)

Mobile.verifyEqual(txtFaqAns1, 'Coming soon')

//Mobile.verifyMatch(txtFaqAns1, 'Coming soon', false)
Mobile.takeScreenshot()

