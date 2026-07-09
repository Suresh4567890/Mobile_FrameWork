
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
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import io.appium.java_client.android.AndroidDriver
import org.openqa.selenium.By


// execution credential automation 1
WebUI.callTestCase(findTestCase('Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/btn_ContactRM'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/btn_ContactRM'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/pic_RM'), 30)

boolean isPhotoPresent = Mobile.waitForElementPresent(
    findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/pic_RM'), 30)
assert isPhotoPresent : "❌ RM photo element is NOT present on screen"
println("✅ RM photo element is present")





Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/btn_ContactRM'), 30)
String fullNameRM = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/txt_fullNam_RM'), 5)
println(fullNameRM)
Mobile.verifyEqual(fullNameRM, "GHAN1205 (RM)")
//automation3
//Mobile.verifyEqual(fullNameRM, "GHAN1205 (RM)")

String emailRM = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/txt_Email_RM'), 5)
println(emailRM)
Mobile.verifyEqual(emailRM, "Customer.support@eib.com")

String phoneRM = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/txt_phone_RM'), 5)
println(phoneRM)
Mobile.verifyEqual(phoneRM, "+97104231777")

String IntroRM = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/txt_Inro_RM'), 5)
println(IntroRM)
Mobile.verifyEqual(IntroRM, "Direct contact details for relationship manager are not available. For support, please reach out to customer service")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/btn_email_RM'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/btn_email_RM'), 30)

// ISSUE

//try {
//	AndroidDriver driver = MobileDriverFactory.getDriver()
//	String currentPackage = driver.getCurrentPackage()
//	String currentActivity = driver.currentActivity()
//
//	println("📱 Current Package: " + currentPackage)
//	println("📱 Current Activity: " + currentActivity)
//
//	// Verify Gmail package is in foreground
//	boolean isGmailOpen = currentPackage.contains("com.google.android.gm") ||
//						  currentPackage.contains("gmail") ||
//						  currentActivity.toLowerCase().contains("gmail") ||
//						  currentActivity.toLowerCase().contains("compose")
//
//	if (isGmailOpen) {
//		println("✅ Gmail opened successfully!")
//	} else {
//		println("❌ Gmail did NOT open. Package: " + currentPackage)
//		KeywordUtil.markFailed("Gmail did not open after tapping Email button!")
//	}
//
//} catch (Exception e) {
//	println("❌ Error verifying Gmail: " + e.getMessage())
//	KeywordUtil.markFailed("Email redirection verification failed!")
//
//} finally {
//	// Step 3: Go back to app after verification
//	Mobile.pressKey(4) // Back button
//	Mobile.delay(1)
//	println("🔙 Returned to app")
//}
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/btn_call_RM'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/btn_call_RM'), 30)
Mobile.delay(3) // Wait for Gmail to open
Mobile.takeScreenshot()
Mobile.delay(2)
Mobile.pressBack()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/btn_call_RM'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactRM/btn_call_RM'), 30)
//Mobile.delay(2)
Mobile.takeScreenshot()
Mobile.delay(2)


// At the end of each test case
//CustomKeywords.'sessionClose.BrowserStackHelper.closeAndStopSession'("passed")
//Mobile.closeApplication()