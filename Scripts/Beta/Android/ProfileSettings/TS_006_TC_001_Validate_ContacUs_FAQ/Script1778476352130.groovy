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

//new ones for for loop

import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory


// execution credential automation 1
WebUI.callTestCase(findTestCase('Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)
//Mobile.delay(4)
AndroidDriver driver = MobileDriverFactory.getDriver()
//Mobile.takeScreenshot()
//Mobile.delay(4)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)
//ok


Mobile.delay(2)

Mobile.scrollToText('Customer support')
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/lnkCustomerSupport'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/lnkCustomerSupport'), 30)
//
//
Mobile.delay(2)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtt_FAQs'), 30)
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtt_FAQs'),
	'FAQs',
	FailureHandling.STOP_ON_FAILURE
)
println("✅ PASSED: 'FAQs' text matched successfully")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtContactUs'), 30)
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtContactUs'),
	'Contact us',
	FailureHandling.STOP_ON_FAILURE
)
println("✅ PASSED: 'Contact us' text matched successfully")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtContactUs'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtContactUs'), 30)


// ============================================================
// ASSERTION 1 - Verify Phone Number is displayed
// ============================================================
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_official_phoneNum'), 30
)


// ===== Verify exact phone number text =====
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_official_phoneNum'),
	'+971 (0)4 231 7777',
	FailureHandling.STOP_ON_FAILURE
)
println("✅ PASSED: Phone number matched → +971 (0)4 231 7777")

// ============================================================
// ASSERTION 2 - Verify Official Email is displayed
// ============================================================
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_officailEmail'), 30
)

// ===== Verify exact email text =====
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_officailEmail'),
	'Customer.support@eib.com',
	FailureHandling.STOP_ON_FAILURE
)
println("✅ PASSED: Email matched → Customer.support@eib.com")

// ============================================================
// ASSERTION 2 - Verify main branch address is displayed
// ============================================================
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_mainBranchAddress'), 30
)



// ===== Verify exact address text =====
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_mainBranchAddress'),
	'''Emirates Investment Bank
Level 15, Festival Tower, Dubai Festival City
PO Box 5503, Dubai, UAE''',
	FailureHandling.STOP_ON_FAILURE
)

println("✅ PASSED: Address matched → Emirates Investment Bank\nLevel 15, Festival Tower, Dubai Festival City\nPO Box 5503, Dubai, UAE")



//

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btnGetCustomerSupport'), 30)
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btnGetCustomerSupport'),
	'Get customer support',
	FailureHandling.STOP_ON_FAILURE
)
println("✅ PASSED: 'Get customer support' text matched successfully")
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btnGetCustomerSupport'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btnGetCustomerSupport'), 30)





Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btnRaiseNewRequest'), 30)
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btnRaiseNewRequest'),
	'Raise new request',
	FailureHandling.STOP_ON_FAILURE
)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/text_text_requestId'), 30)
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/text_text_requestId'),
	'Request ID',
	FailureHandling.STOP_ON_FAILURE
)






//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/text_text_requestId'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/text_text_requestId'), 30)
//
// THIS NEEDS TO BE VERIFIED ON LATER STAGE

//// Fetch the text of the username element and store in variable
//String text_comment = Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_comment'), 5)
//println(text_comment)
//Mobile.verifyEqual(text_comment, "comment")
//
//
//// Fetch the text of the username element and store in variable
//String text_IssueType = Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_issueType'), 5)
//println(text_IssueType)
//Mobile.verifyEqual(text_IssueType, "App log in issues")
//
//// Fetch the text of the username element and store in variable
//String text_description = Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_description'), 5)
//println(text_description)
//Mobile.verifyEqual(text_description, "We are looking into your ticket. Will get back to you soon")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_contactRM'), 30)
// Fetch the text of the username element and store in variable
String btn_contactRm = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_contactRM'), 20)
println(btn_contactRm)
Mobile.verifyEqual(btn_contactRm, "Contact RM")
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btn_back'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btn_back'), 30)


//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btnRaiseNewRequest'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btnRaiseNewRequest'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/dropdownIssueCategory'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/dropdownIssueCategory'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/issue1'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/issue1'), 30)










// Step 1: Wait for text box to appear
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/textbxIssueCategory'), 30
)

// Step 2: Tap the text box to focus
Mobile.tap(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/textbxIssueCategory'), 30
)

// Step 3: Enter the value
//Mobile.setText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/textbxIssueCategory'),
//	'Your Text Here',
//	30
//)
String Issuetext='Issues'
for (int i = 0; i < Issuetext.length(); i++) {
	driver.executeScript('mobile: type', [('text') : String.valueOf(Issuetext.charAt(i))])
	Thread.sleep(500)
}

try {
	Mobile.hideKeyboard()
} catch (Exception e) {
	e.printStackTrace()
}



//Mobile.pressBack()
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btn_sendCustomerSupport'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btn_sendCustomerSupport'), 30)
//

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_requestSuccessfulMsg'), 30)
String reqSuccessfulMessage = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_requestSuccessfulMsg'), 20)
Mobile.verifyEqual(reqSuccessfulMessage, "Request submitted successfully")

Mobile.takeScreenshot()


String generatedRequestId = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txt_newGeneratedRequestId'), 20)
println(generatedRequestId)
// assertion needs to be peformed with contains function
//
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btnGoToProfile'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/btnGoToProfile'), 30)
//
Mobile.scrollToText('Customer support')
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/lnkCustomerSupport'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/lnkCustomerSupport'), 30)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/lnk_contactUs'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/lnk_contactUs'), 30)
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/btn_GetCustomerSupport'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/customerSupport/btn_GetCustomerSupport'), 30)
////need to particular request id is present

//String NumRequestId = Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/RequestidNum'), 5)
//println(NumRequestId)
Mobile.takeScreenshot()




//
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Profile/txt_FAQs'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Profile/txt_FAQs'), 30)
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Profile/btn_expand_FAQ'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Profile/btn_expand_FAQ'), 30)
//
//String faqAnswer = Mobile.getText(
//	findTestObject('Object Repository/Beta/Profile/txt_faq_answer'), 5)
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Profile/collapseFaq'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Profile/collapseFaq'), 30)
//String faqQuestion = Mobile.getText(
//	findTestObject('Object Repository/Beta/Profile/txt_FAQ_Question'), 5)
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//Mobile.closeApplication()