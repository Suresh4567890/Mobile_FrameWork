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




Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/lnk_customer_support'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/lnk_customer_support'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/lnk_contact_us'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/lnk_contact_us'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txt_phone_Num'), 30)
String eibPhoneNum = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txt_phone_Num'), 20)
println(eibPhoneNum)
Mobile.verifyEqual(eibPhoneNum, "+971 (0)4 231 7777")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txt_email'), 30)
String eibEmail = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txt_email'), 20)
println(eibEmail)
Mobile.verifyEqual(eibEmail, "Customer.support@eib.com")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txt_address'), 30)
String eibAddress = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txt_address'), 5)
println(eibAddress)
Mobile.verifyEqual(eibAddress, "Emirates Investment Bank\nLevel 15, Festival Tower, Dubai Festival City\nPO Box 5503, Dubai, UAE")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/btn_getCustomerSupport'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/btn_getCustomerSupport'), 30)

//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/txt_request_id'), 30)
//
//Mobile.verifyElementExist(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/txt_request_id'), 10)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/btn_raise_new_request'), 30)

Mobile.verifyElementExist(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/btn_raise_new_request'), 10)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/btn_raise_new_request'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/category_dropdown'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/category_dropdown'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/category_dropdown_first_ele'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/category_dropdown_first_ele'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txtbx_customer_support_comment'), 30)
def comment1 = 'comment'
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txtbx_customer_support_comment'), 10)

//for (int i = 0; i < comment1.length(); i++) {
//	driver.executeScript("mobile: type", ['text': String.valueOf(comment1.charAt(i))])
//	Thread.sleep(100) // 500ms per char is excessive
//}

for (char c : comment1.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}


//driver.executeScript('mobile: type', [('text'): '\n'])

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/category_dropdown'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/category_dropdown'), 30)

//for (int i = 0; i < comment1.length(); i++) {
//	driver.executeScript('mobile: type', [('text') : String.valueOf(comment1.charAt(i))])
//	Thread.sleep(500)
//}
//driver.executeScript('mobile: type', [('text'): '\n'])
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/btn_customerSupportSend'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/btn_customerSupportSend'), 30)
Mobile.takeScreenshot()


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txt_newlyGeneratedRequestId'), 30)
String newRequestId = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txt_newlyGeneratedRequestId'), 20)
println(newRequestId)
//assert req_newId.contains("Request ID:"), "Text does not contain 'Request ID:'. Actual: ${req_newId}"






Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txt_requestSubmitConfirmation'), 30)

String req_confText1 = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txt_requestSubmitConfirmation'), 20)
println(req_confText1)
Mobile.verifyEqual(req_confText1, "Request submitted successfully")




Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/btn_goToProfile'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/btn_goToProfile'), 30)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/lnk_customer_support'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/lnk_customer_support'), 30)
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/lnk_contact_us'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/lnk_contact_us'), 30)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/btn_getCustomerSupport'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/btn_getCustomerSupport'), 30)

Mobile.takeScreenshot()


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txt_prevCreateRequestID'), 30)
String id_previouslyCreated = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_official_Details_validation/txt_prevCreateRequestID'), 20)
println(id_previouslyCreated)
//Mobile.verifyEqual(newRequestId, id_previouslyCreated)
Mobile.verifyMatch(newRequestId, ".*${id_previouslyCreated}.*", true)
Mobile.closeApplication()
