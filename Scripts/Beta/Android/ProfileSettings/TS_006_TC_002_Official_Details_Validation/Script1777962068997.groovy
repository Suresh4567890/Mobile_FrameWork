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

//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/lnk_customerSupport'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/lnk_customerSupport'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/lnk_contactUs'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/lnk_contactUs'), 30)

String eibPhoneNum = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/txt_official_eib_ph'), 
    5)

println(eibPhoneNum)

Mobile.verifyEqual(eibPhoneNum, '+971 (0)4 231 7777')

String eibEmail = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/txt_Email'), 5)

println(eibEmail)

Mobile.verifyEqual(eibEmail, 'Customer.support@eib.com')

String eibAddress = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/txt_eib_address'), 
    5)

println(eibAddress)

Mobile.verifyEqual(eibAddress, 'Emirates Investment Bank\nLevel 15, Festival Tower, Dubai Festival City\nPO Box 5503, Dubai, UAE')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/btn_GetCustomerSupport'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/btn_GetCustomerSupport'), 30)

//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/txt_request_id'), 30)
//
//Mobile.verifyElementExist(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/txt_request_id'), 10)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/btn_raise_a_request'), 
    30)

Mobile.verifyElementExist(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/btn_raise_a_request'), 10)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/btn_raise_a_request'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/select_category_dropdown'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/select_category_dropdown'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/dropdown_firstEle'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/dropdown_firstEle'), 30)

def comment1 = 'comment'

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/txtbx_customerSupport_comments'), 10)

for (int i = 0; i < comment1.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(comment1.charAt(i))])

    Thread.sleep(500)
}

driver.executeScript('mobile: type', [('text') : '\n'])

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/btn_customerSupport_send'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/btn_customerSupport_send'), 30)

Mobile.takeScreenshot()

// isssue needs to be resolved
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/txt_requetst_submit_confirmation'), 30)
//
//String req_confText = Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/customerSupport/txt_requetst_submit_confirmation'), 5)
//println(req_confText)
//Mobile.verifyEqual(req_confText, "Request submitted successfully")
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/txt_new_requestid_text'), 
    30)

String req_newId = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/txt_new_requestid_text'), 
    5)

println(req_newId)

assert req_newId.contains('Request ID:')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/btn_goToProfile'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/btn_goToProfile'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/lnk_customerSupport'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/lnk_customerSupport'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/lnk_contactUs'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/lnk_contactUs'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/btn_GetCustomerSupport'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/btn_GetCustomerSupport'), 30)

Mobile.takeScreenshot()

