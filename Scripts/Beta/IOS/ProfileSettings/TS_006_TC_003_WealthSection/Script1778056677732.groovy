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
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.ios.IOSDriver as IOSDriver

WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

IOSDriver driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/lnk_customerSupport'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/lnk_customerSupport'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_Faq'), 30)
String txtFaq_ios = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_Faq'), 20)
println(txtFaq_ios)
Mobile.verifyEqual(txtFaq_ios, "FAQs")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_Faq'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_Faq'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_faqQue'), 30)
String txtFaqQue_ios = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_faqQue'), 20)
println(txtFaqQue_ios)
Mobile.verifyEqual(txtFaqQue_ios, "What is accordion in UI design?")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/btn_expandFaq'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/btn_expandFaq'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_faq_answer'), 30)
String txtFaqAns_ios = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_faq_answer'), 20)
println(txtFaqAns_ios)
Mobile.verifyEqual(txtFaqAns_ios, "An accordion is a vertically stacked list of items that can be expanded or collapsed to reveal more information.")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/btn_back'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/btn_back'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/btn_back2'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/btn_back2'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/lnk_wealth'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/lnk_wealth'), 30)

Mobile.delay(2)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_comingSoon'), 30)
String txtcomingSoon_ios = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_comingSoon'), 20)
println(txtcomingSoon_ios)
Mobile.verifyEqual(txtcomingSoon_ios, "Coming soon")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_wealth_heading'), 30)
String txtWealthHeading = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_wealth_heading'), 20)
println(txtWealthHeading)
Mobile.verifyEqual(txtWealthHeading, "Wealth")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_wealthContent'), 30)
String txtWealthcontent = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_wealthContent'), 20)
println(txtWealthcontent)
Mobile.verifyEqual(txtWealthcontent, "Wealth coming soon!")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/btn_backWealth'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/btn_backWealth'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_ProfileSettings'), 30)
String txtProfileSettings = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_ProfileSettings'), 20)
println(txtProfileSettings)
Mobile.verifyEqual(txtProfileSettings, "Profile settings")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/lnk_wealth'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/lnk_wealth'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_comingSoon'), 30)
String txtFaqAns1 = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_wealthSection/txt_comingSoon'), 20)
println(txtFaqAns1)
Mobile.verifyEqual(txtFaqAns1, "Coming soon")

Mobile.closeApplication()