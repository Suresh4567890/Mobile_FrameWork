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

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'),
	30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/lnkSecurity'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/lnkSecurity'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/toggle_icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/toggle_icon'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/txt_Enable_Biometric_Credential'), 30)
String txtEnableBiometricCredential = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/txt_Enable_Biometric_Credential'),
	20)

println(txtEnableBiometricCredential)

Mobile.verifyEqual(txtEnableBiometricCredential, 'Enable biometric credential')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/txt_use_faceId'), 30)
String useFaceId = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/txt_use_faceId'),
	20)

println(useFaceId)

Mobile.verifyEqual(useFaceId, 'Use Face ID to proceed')




Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/pass_Biometric'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/pass_Biometric'), 30)
Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/txt_Enabled'), 30)
String txtEnabled = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/txt_Enabled'),
	20)

println(txtEnabled)

Mobile.verifyEqual(txtEnabled, 'Enabled')

//TOAST MESSAGE  (INSPECT ISSUE)
//String txtEnabled = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/txt_Enabled'),
//	5)
//
//println(txtEnabled)
//
//Mobile.verifyEqual(txtEnabled, 'Enabled')


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/btn_back_security'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/btn_back_security'), 30)

driver.executeScript("mobile: scroll", [
	direction: "down"
])


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/lnk_logout'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/lnk_logout'), 30)



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/btn_logout2'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/btn_logout2'), 30)



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/btn_loginWithBiometric'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/btn_loginWithBiometric'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/biometricPass2'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/biometricPass2'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'),
	30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/lnkSecurity'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/lnkSecurity'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/toggle_icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/toggle_icon'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/pass_Biometric'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/pass_Biometric'), 30)

Mobile.takeScreenshot()


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/txtDisabled'), 30)
String txtDisabled = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/txtDisabled'),
	20)

println(txtDisabled)

Mobile.verifyEqual(txtDisabled, 'Disabled')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/btn_back_security'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/btn_back_security'), 30)

driver.executeScript("mobile: scroll", [
	direction: "down"
])


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/lnk_logout'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/lnk_logout'), 30)



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/btn_logout2'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/btn_logout2'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/biometricSection'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/biometricSection'), 30)

Mobile.takeScreenshot()


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/txtbx_password'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_biometric_authentication_enable/txtbx_password'), 30)

Mobile.closeApplication()
